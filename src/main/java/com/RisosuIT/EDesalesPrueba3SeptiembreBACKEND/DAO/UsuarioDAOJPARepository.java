package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOUsuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UsuarioDAOJPARepository extends JpaRepository<DTOUsuario, Integer>{
    DTOUsuario findByNombreUsuario(String nombreUsuario);
    DTOUsuario findByCorreo(String correo);
}
