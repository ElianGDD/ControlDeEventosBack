package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "reset_password")
public class DTOResetPassword {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_password")
    private int idPassword;
    @Column(name = "token")
    private String token;
    @Column(name = "expirar")
    private LocalDateTime expirar;
    @JoinColumn(name = "fk_usuario")
    @OneToOne
    private DTOUsuario fkUsuario;


    public int getIdPassword() {
        return idPassword;
    }

    public void setIdPassword(int idPassword) {
        this.idPassword = idPassword;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public LocalDateTime getExpirar() {
        return expirar;
    }

    public void setExpirar(LocalDateTime expirar) {
        this.expirar = expirar;
    }

    public DTOUsuario getFkUsuario() {
        return fkUsuario;
    }

    public void setFkUsuario(DTOUsuario fkUsuario) {
        this.fkUsuario = fkUsuario;
    }


}
