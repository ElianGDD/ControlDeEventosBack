package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.RESTCONTROLLER;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO.EmailService;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO.ResetPasswordRepository;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO.UsuarioDAOJPARepository;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO.UsuarioDAORepository;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOResetPassword;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOUsuario;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.Result;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties.Http;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/SendEmail")
public class RestControllerConfirmUser {

    @Autowired
    EmailService emailService;
    @Autowired
    UsuarioDAORepository usuarioDAORepository;
    @Autowired
    UsuarioDAOJPARepository usuarioDAOJPARepository;
    @Autowired
    ResetPasswordRepository resetPasswordRepository;

    @PostMapping
    public ResponseEntity<String> SendEmailConfirmUser(@RequestParam String email) {
        try {
            DTOUsuario usuario = usuarioDAOJPARepository.findByCorreo(email);
            if (usuario == null) {
                return ResponseEntity.badRequest().body("Usuario no encontrado");
            }

            String token = UUID.randomUUID().toString();
            DTOResetPassword tokenAUsar = new DTOResetPassword();
            tokenAUsar.setToken(token);
            tokenAUsar.setExpirar(LocalDateTime.now().plusMinutes(15));
            tokenAUsar.setFkUsuario(usuario);

            resetPasswordRepository.save(tokenAUsar);

            // Aquí pasamos también el token
            emailService.sendEmailConfirmUser(email, token);

            return ResponseEntity.ok("Correo de verificación enviado");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No se pudo enviar el correo");
        }
    }

    @GetMapping("/Confirm")
    public ResponseEntity<String> confirmar(@RequestParam String email, @RequestParam String token) {
        try {
            DTOResetPassword validarToken = resetPasswordRepository.findByToken(token);
            if (validarToken == null || validarToken.getExpirar().isBefore(LocalDateTime.now())) {
                return ResponseEntity.badRequest().body("token invalido");
            }

            DTOUsuario usuario = validarToken.getFkUsuario();
            if (!usuario.getCorreo().equals(email)) {
                return ResponseEntity.badRequest().body("Email invalido");
            }

            usuario.setActivo(true);
            usuarioDAOJPARepository.save(usuario);
            resetPasswordRepository.delete(validarToken);

            return ResponseEntity.noContent().build(); 
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Fallo la petición");
        }
    }

}
