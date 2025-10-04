package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOEventoAuditoria;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.Result;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class EventoAuditoriaDAORepository implements EventoAuditoriaDAOInterface {

    @Autowired
    EntityManager entityManager;
    @Autowired
    EventoAuditoriaDAOJPARepository eventoAuditoriaDAOInterface;
    

    @Override
    public List<DTOEventoAuditoria> getAllEventos() {
        Result result = new Result();
        List<DTOEventoAuditoria> eventos = new ArrayList<>();

        try {
            eventos = eventoAuditoriaDAOInterface.findAll();
            result.correct = true;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
        }
        return eventos;
    }

    @Override
    public DTOEventoAuditoria getEventoAuditoria(int id) {
        Result result = new Result();
        DTOEventoAuditoria eventoAuditoria = new DTOEventoAuditoria();
        try {
            eventoAuditoria = entityManager.find(DTOEventoAuditoria.class, id);
            result.correct = true;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
        }
        return eventoAuditoria;
    }

    @Transactional
    @Override
    public Result postEvento(DTOEventoAuditoria evento) {
        Result result = new Result();
        try {
            entityManager.persist(evento);
            result.correct = true;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
        }
        return result;
    }

    @Transactional
    @Override
    public Result putEvento(DTOEventoAuditoria evento) {
        Result result = new Result();
        try {
            entityManager.merge(evento);
            result.correct = true;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
        }
        return result;
    }

    @Transactional
    @Override
    public Result deleteEvento(int id) {
        Result result = new Result();
        DTOEventoAuditoria evento = new DTOEventoAuditoria();

        try {
            evento = entityManager.find(DTOEventoAuditoria.class, id);
            entityManager.remove(evento);
            result.correct = true;

        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
        }
        return result;
    }

}
