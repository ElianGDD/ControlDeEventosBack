package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.RESTCONTROLLER;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO.EventoAuditoriaDAOService;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO.RolDAOService;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO.UsuarioDAOJPARepository;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO.UsuarioDAOService;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOEventoAuditoria;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTORol;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOUsuario;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.JwtResponse;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.LoginRequest;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.Result;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.SECURITY.JwtUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Usuarios")
public class RestControllerCRUD {

    @Autowired
    private UsuarioDAOService usuarioDAOService;
    @Autowired
    private RolDAOService rolDAOService;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UsuarioDAOJPARepository usuarioDAOJPARepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private EventoAuditoriaDAOService eventoAuditoriaDAOService;

    @GetMapping
    public ResponseEntity getUsuarios(@RequestHeader("Authorization") String authHeader) {
        try {

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Falta token o formato incorrecto");
            }

            String token = authHeader.substring(7);

            String username = jwtUtil.extractUsername(token);
            String rol = jwtUtil.extractRol(token);

            System.out.println("Usuario del token: " + username);
            System.out.println("Rol del token: " + rol);

            List<DTOUsuario> usuarios = usuarioDAOService.getAllUsuario();
            if (!usuarios.isEmpty()) {
                return ResponseEntity.ok(usuarios);
            } else {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No hay usaurios");
            }

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Fallo petición");
        }
    }

    @GetMapping("/GetUsuario")
    public ResponseEntity getUsuario(@RequestParam int id, @RequestHeader("Authorization") String authHeader) {
        try {

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Falta token o formato incorrecto");
            }

            String token = authHeader.substring(7);

            String username = jwtUtil.extractUsername(token);
            String rol = jwtUtil.extractRol(token);

            System.out.println("Usuario del token: " + username);
            System.out.println("Rol del token: " + rol);
            Optional<DTOUsuario> usuario = usuarioDAOService.getUsuario(id);
            if (!usuario.isEmpty()) {
                return ResponseEntity.ok(usuario);
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Usuario vacio");
            }

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Usuario no encontrado");
        }
    }

    @GetMapping("/GetAllRoles")
    public ResponseEntity geAlltRoles(@RequestHeader("Authorization") String authHeader) {
        try {
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Falta token o formato incorrecto");
            }

            String token = authHeader.substring(7);

            String username = jwtUtil.extractUsername(token);
            String rol = jwtUtil.extractRol(token);

            System.out.println("Usuario del token: " + username);
            System.out.println("Rol del token: " + rol);

            List<DTORol> roles = rolDAOService.getAllRol();
            if (!roles.isEmpty()) {
                return ResponseEntity.ok(roles);
            } else {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Sin roles");
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("fallo en la petición");
        }
    }

    @GetMapping("/GetAllEventosAuditoria")
    public ResponseEntity getAllEventoAuditoria(@RequestHeader("Authorization") String authHeader) {
        try {
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Falta token o formato incorrecto");
            }
            Result result = new Result();
            List<DTOEventoAuditoria> eventos = new ArrayList<>();

            String token = authHeader.substring(7);

            String username = jwtUtil.extractUsername(token);
            String rol = jwtUtil.extractRol(token);

            eventos = eventoAuditoriaDAOService.getAllEventos();

            if (!eventos.isEmpty()) {
                return ResponseEntity.ok(eventos);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No hay eventos");
            }

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Fallo en petición");
        }

    }

    @GetMapping("/GetEvento")
    public ResponseEntity getEvento(@RequestParam int id, @RequestHeader("Authorization") String authHeader) {
        try {
            if (authHeader == null || !authHeader.startsWith("Bearer")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Falta token o formato incorrecto");
            }
            String token = authHeader.substring(7);
            String username = jwtUtil.extractUsername(token);
            String rol = jwtUtil.extractRol(token);
            System.out.println("Usuario del token: " + username);
            System.out.println("Rol del token: " + rol);
            DTOEventoAuditoria evento = eventoAuditoriaDAOService.getEvento(id);
            if (evento != null) {
                return ResponseEntity.ok(evento);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontro evento");
            }

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Fallo en requerir usuarios");
        }

    }

    @PostMapping("/PostUsuario")
    public ResponseEntity postUsuario(@RequestBody DTOUsuario usuario, @RequestHeader("Authorization") String authHeader) {
        try {

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Falta token o formato incorrecto");
            }

            String token = authHeader.substring(7);

            String username = jwtUtil.extractUsername(token);
            String rol = jwtUtil.extractRol(token);

            System.out.println("Usuario del token: " + username);
            System.out.println("Rol del token: " + rol);

            Result result = usuarioDAOService.postUsuario(usuario);
            if (result.correct != false) {
                return ResponseEntity.ok(HttpStatus.OK);
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Insertar Usuario Fallo");
            }

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Fallo en la petición");
        }
    }

    @GetMapping("/GetEstadoUsuario")
    public ResponseEntity estadoUsuario(@RequestParam String email) {
        try {
            DTOUsuario usuario = usuarioDAOJPARepository.findByCorreo(email);
            if (usuario == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(usuario == null);
            }

            if (usuario.getActivo() == true) {
                return ResponseEntity.ok(usuario);
            } else {
                return ResponseEntity.ok(usuario);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error");
        }
    }

    @PostMapping("/login")
    public ResponseEntity tokenLogin(@RequestBody LoginRequest request) {
        DTOUsuario usuario = usuarioDAOJPARepository.findByNombreUsuario(request.getUsername());

        if (usuario == null || !passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales inválidas");
        }

        String token = jwtUtil.generateToken(usuario.getNombreUsuario(), usuario.getFkRol().getNombreRol());

        JwtResponse jwtResponse = new JwtResponse(token, usuario.getNombreUsuario(), usuario.getFkRol().getNombreRol());

        return ResponseEntity.ok(jwtResponse);
    }

    @PostMapping("/PostEvento")
    public ResponseEntity postEvento(@RequestBody DTOEventoAuditoria evento, @RequestHeader("Authorization") String authHeader) {
        try {
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Falta token o formato incorrecto");
            }

            String token = authHeader.substring(7);

            String username = jwtUtil.extractUsername(token);
            String rol = jwtUtil.extractRol(token);

            System.out.println("Usuario del token: " + username);
            System.out.println("Rol del token: " + rol);

            eventoAuditoriaDAOService.postEvento(evento);
            return ResponseEntity.ok("ok");

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error en la transaccion");

        }
    }

    @PutMapping("/PutUsuario")
    public ResponseEntity putUsuario(@RequestBody DTOUsuario usuario, @RequestHeader("Authorization") String authHeader) {
        try {
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Falta token o formato incorrecto");
            }

            String token = authHeader.substring(7);

            String username = jwtUtil.extractUsername(token);
            String rol = jwtUtil.extractRol(token);
            Result result = usuarioDAOService.putUsuario(usuario);
            if (result.correct != false) {
                return ResponseEntity.ok(HttpStatus.OK);
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Insertar Usuario Fallo");
            }
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Fallo en la petición");
        }
    }

    @PutMapping("/PutEvento")
    public ResponseEntity putEvento(@RequestBody DTOEventoAuditoria eventoAuditoria, @RequestHeader("Authorization") String authHeader) {
        try {
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Falta token o formato incorrecto");
            }

            String token = authHeader.substring(7);

            String username = jwtUtil.extractUsername(token);
            String rol = jwtUtil.extractRol(token);

            eventoAuditoriaDAOService.putEvento(eventoAuditoria);

            return ResponseEntity.ok("Ok");

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al actualizar evento");
        }
    }

    @DeleteMapping("/DeleteUsuario")
    public ResponseEntity deleteUsuario(@RequestParam int id, @RequestHeader("Authorization") String authHeader) {
        try {

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Falta token o formato incorrecto");
            }

            String token = authHeader.substring(7);

            String username = jwtUtil.extractUsername(token);
            String rol = jwtUtil.extractRol(token);

            System.out.println("Usuario del token: " + username);
            System.out.println("Rol del token: " + rol);

            Result result = usuarioDAOService.deleteUsuario(id);
            if (result.correct != false) {
                return ResponseEntity.ok(HttpStatus.OK);
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Insertar Usuario Fallo");
            }
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Fallo en la petición");
        }
    }

    @DeleteMapping("/DeleteEvento")
    public ResponseEntity deleteEvento(@RequestParam int id, @RequestHeader("Authorization") String authHeader) {

        try {
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Falta token o formato incorrecto");
            }

            String token = authHeader.substring(7);

            String username = jwtUtil.extractUsername(token);
            String rol = jwtUtil.extractRol(token);

            System.out.println("Usuario del token: " + username);
            System.out.println("Rol del token: " + rol);
            eventoAuditoriaDAOService.deleteEvento(id);
            return ResponseEntity.ok("okey");
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Fallo en eliminar usuario");
        }
    }

}
