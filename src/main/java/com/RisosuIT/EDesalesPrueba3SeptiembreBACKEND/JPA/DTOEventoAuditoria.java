package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "evento_auditoria")
public class DTOEventoAuditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_evento_auditoria")
    private int idEventoAuditoria;
    @Column(name = "tipo_evento")
    private String tipoEvento;
    @Column(name = "momento_registrado")
    private LocalDateTime  momentoRegistrado;
    @Column(name = "descripcion")
    private String descripcion;
    @JoinColumn(name = "fk_usuario")
    @ManyToOne
    private DTOUsuario fkUsuario;

    public int getIdEventoAuditoria() {
        return idEventoAuditoria;
    }

    public void setIdEventoAuditoria(int idEventoAuditoria) {
        this.idEventoAuditoria = idEventoAuditoria;
    }

    public String getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(String tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public LocalDateTime  getMomentoRegistrado() {
        return momentoRegistrado;
    }

    public void setMomentoRegistrado(LocalDateTime  momentoRegistrado) {
        this.momentoRegistrado = momentoRegistrado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public DTOUsuario getFkUsuario() {
        return fkUsuario;
    }

    public void setFkUsuario(DTOUsuario fkUsuario) {
        this.fkUsuario = fkUsuario;
    }
    
    

}
