package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOUsuario;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.Result;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDAOService {

    @Autowired
    UsuarioDAORepository usuarioDAORepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<DTOUsuario> getAllUsuario() {
        List<DTOUsuario> usuarios = usuarioDAORepository.getALLUsuarios();
        return usuarios;
    }

    public Optional<DTOUsuario> getUsuario(int id) {
        Optional<DTOUsuario> usuario = usuarioDAORepository.getUsuario(id);
        return usuario;
    }

    public Result postUsuario(DTOUsuario usuario) {
        String encodedPassword = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(encodedPassword);
        Result result = usuarioDAORepository.postUsuario(usuario);
        return result;
    }

    public Result putUsuario(DTOUsuario usuario) {
        String password = usuario.getPassword();

        if (password != null && !password.startsWith("$2a$") && !password.startsWith("$2b$")) {
            String encodedPassword = passwordEncoder.encode(password);
            usuario.setPassword(encodedPassword);
        }
        Result result = usuarioDAORepository.putUsuario(usuario);
        return result;
    }

    public Result deleteUsuario(int id) {
        Result result = usuarioDAORepository.deleteUsuario(id);
        return result;
    }

}
