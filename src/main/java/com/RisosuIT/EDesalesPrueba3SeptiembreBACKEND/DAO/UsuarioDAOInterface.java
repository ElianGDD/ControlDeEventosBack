package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOUsuario;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.Result;
import java.util.List;
import java.util.Optional;


public interface UsuarioDAOInterface {
    public List<DTOUsuario> getALLUsuarios();
    public Result postUsuario(DTOUsuario usuario);
    public Result putUsuario(DTOUsuario usuario);
    public Result deleteUsuario(int idUsuario);
    public Optional<DTOUsuario> getUsuario(int id);
    public Result putUsuarioVerificado(String correo);

}
