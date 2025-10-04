package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOEventoAuditoria;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EventoAuditoriaDAOJPARepository extends JpaRepository<DTOEventoAuditoria, Integer>{

}
