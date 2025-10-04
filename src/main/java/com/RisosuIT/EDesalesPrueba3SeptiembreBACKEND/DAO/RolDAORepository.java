package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTORol;
import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.Result;
import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class RolDAORepository implements  RolDAOInterface{
    @Autowired
    RolDAOJPARepository rolDAOJPARepository;
    @Autowired
    EntityManager entityManager;

    @Override
    public List<DTORol> getAllRol() {
        Result result = new Result ();
        List<DTORol> roles = new ArrayList<>();
        try {
            roles = rolDAOJPARepository.findAll();
            
            result.correct = true;
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            
        }
        
        return roles;
    }

}
