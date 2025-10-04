package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOEventoAuditoria;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.Result;
import java.util.List;


public interface EventoAuditoriaDAOInterface {
    public List<DTOEventoAuditoria> getAllEventos();
    public DTOEventoAuditoria getEventoAuditoria(int id);
    public Result postEvento(DTOEventoAuditoria evento);
    public Result putEvento(DTOEventoAuditoria evento);
    public Result deleteEvento(int id);
}
