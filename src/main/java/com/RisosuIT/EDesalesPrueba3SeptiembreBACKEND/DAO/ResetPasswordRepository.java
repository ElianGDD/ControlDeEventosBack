package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO;

import com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA.DTOResetPassword;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ResetPasswordRepository extends JpaRepository<DTOResetPassword, Integer>{
    public DTOResetPassword findByToken(String token);

}
