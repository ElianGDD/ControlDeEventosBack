package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOEventoAuditoria;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOUsuario;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.Result;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventoAuditoriaDAOService {
    @Autowired
    EventoAuditoriaDAORepository eventoAuditoriaDAORepository;
    @Autowired
    UsuarioDAOJPARepository usuarioDAOJPARepository;
    
    public List<DTOEventoAuditoria> getAllEventos(){
        
        List<DTOEventoAuditoria>eventos = eventoAuditoriaDAORepository.getAllEventos();
        return eventos;
    }
    public DTOEventoAuditoria getEvento(int id){
        DTOEventoAuditoria evento = eventoAuditoriaDAORepository.getEventoAuditoria(id);
        return evento;
    }
    public Result postEvento(DTOEventoAuditoria evento){
        Result result = new Result();
        DTOUsuario usuario = usuarioDAOJPARepository.findByNombreUsuario(evento.getFkUsuario().getNombreUsuario());
        evento.setFkUsuario(usuario);
        return result = eventoAuditoriaDAORepository.postEvento(evento);
    }
    public Result putEvento(DTOEventoAuditoria evento){
        Result result = new Result ();
        return result = eventoAuditoriaDAORepository.putEvento(evento);
    }
    public Result deleteEvento(int id){
        Result result = new Result ();
        return result = eventoAuditoriaDAORepository.deleteEvento(id);
    }

}
