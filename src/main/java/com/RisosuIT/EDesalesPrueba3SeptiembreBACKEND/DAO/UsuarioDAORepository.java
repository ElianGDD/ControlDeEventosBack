package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOUsuario;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.Result;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UsuarioDAORepository implements UsuarioDAOInterface {

    @Autowired
    EntityManager entityManager;
    @Autowired
    UsuarioDAOJPARepository usuarioDAOJPARepository;

    @Override
    public List<DTOUsuario> getALLUsuarios() {
        Result result = new Result();
        List<DTOUsuario> usuarios = new ArrayList<>();
        try {
            usuarios = usuarioDAOJPARepository.findAll();
            result.correct = true;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;

        }
        return usuarios;
    }

    @Transactional
    @Override
    public Result postUsuario(DTOUsuario usuario) {
        Result result = new Result();
        try {
            entityManager.persist(usuario);
            result.correct = true;

        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;

    }

    @Transactional
    @Override
    public Result putUsuario(DTOUsuario usuario) {
        Result result = new Result();
        try {

            entityManager.merge(usuario);
            result.correct = true;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

    @Transactional
    @Override
    public Result deleteUsuario(int idUsuario) {
        Result result = new Result();
        try {
            DTOUsuario usuario = entityManager.find(DTOUsuario.class, idUsuario);

            if (usuario == null) {
                result.correct = false;
                result.errorMessage = "Usuario no encontrado";
                return result;
            }

      
            entityManager.createQuery("DELETE FROM DTOResetPassword r WHERE r.fkUsuario.idUsuario = :id")
                    .setParameter("id", idUsuario)
                    .executeUpdate();

            entityManager.createQuery("DELETE FROM DTOEventoAuditoria e WHERE e.fkUsuario.idUsuario = :id")
                    .setParameter("id", idUsuario)
                    .executeUpdate();

            
            entityManager.remove(usuario);

            result.correct = true;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

    @Override
    public Optional<DTOUsuario> getUsuario(int id) {
        Result result = new Result();
        Optional<DTOUsuario> usuario = Optional.empty();
        try {
            usuario = usuarioDAOJPARepository.findById(id);
            result.correct = true;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return usuario;
    }

    @Override
    public Result putUsuarioVerificado(String correo) {
        Result result = new Result();
        DTOUsuario usuario = new DTOUsuario();
        try {
            usuario = usuarioDAOJPARepository.findByCorreo(correo);
            usuario.setActivo(true);
            result.correct = true;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
        }
        return result;
    }

}
