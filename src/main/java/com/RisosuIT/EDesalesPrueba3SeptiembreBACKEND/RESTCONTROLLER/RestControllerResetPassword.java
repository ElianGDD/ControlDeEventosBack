package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.RESTCONTROLLER;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO.EmailService;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO.ResetPasswordRepository;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO.UsuarioDAOJPARepository;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOResetPassword;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOUsuario;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.Result;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/password")
public class RestControllerResetPassword {

    @Autowired
    EmailService emailService;
    @Autowired
    UsuarioDAOJPARepository usuarioDAOJPARepository;
    @Autowired
    ResetPasswordRepository resetPasswordRepository;

    @PostMapping("/forgot")
    public ResponseEntity<String> forgotPassword(@RequestParam String correo) {
        DTOUsuario usuario = usuarioDAOJPARepository.findByCorreo(correo);
        if (usuario == null) {
            return ResponseEntity.badRequest().body("Usuario no encontrado");
        }
        String token = UUID.randomUUID().toString();
        DTOResetPassword resetPassword = new DTOResetPassword();
        resetPassword.setToken(token);
        resetPassword.setExpirar(LocalDateTime.now().plusHours(1));
        resetPassword.setFkUsuario(usuario);
        try {
            resetPasswordRepository.save(resetPassword);
            emailService.sendPasswordResetEmail(correo, token);
        } catch (Exception e) {
            Result result = new Result();
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            return ResponseEntity.badRequest().body(result.errorMessage);
        }

        return ResponseEntity.ok("Correo de recuperación enviado");
    }

    @PostMapping("/Reset")
    public ResponseEntity<String> resetPassword(
            @RequestParam String token,
            @RequestParam String newPassword) {
        Result result = new Result();
        DTOResetPassword resetPassword = resetPasswordRepository.findByToken(token);
        if (resetPassword == null || resetPassword.getExpirar().isBefore(LocalDateTime.now())) {
            return ResponseEntity.badRequest().body("Token inválido o expirado");
        }
        DTOUsuario usuario = resetPassword.getFkUsuario();
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String encodedPassword = encoder.encode(newPassword);
        try {
            usuario.setPassword(encodedPassword);
            usuarioDAOJPARepository.save(usuario);
            resetPasswordRepository.delete(resetPassword);
        } catch (Exception e) {
            result.errorMessage = e.getLocalizedMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result.errorMessage);
        }

        return ResponseEntity.ok("Contraseña actualizada con exito");

    }
    

}
