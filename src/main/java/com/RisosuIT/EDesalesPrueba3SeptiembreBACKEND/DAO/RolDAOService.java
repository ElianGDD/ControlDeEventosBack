package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTORol;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RolDAOService {
    @Autowired
    RolDAORepository rolDAORepository;
    
    public List<DTORol> getAllRol(){
        List<DTORol> roles = new ArrayList<>();
        return roles = rolDAORepository.getAllRol();
    }

}
