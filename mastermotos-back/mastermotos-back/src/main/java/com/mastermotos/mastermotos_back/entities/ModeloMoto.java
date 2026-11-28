package com.mastermotos.mastermotos_back.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "modeloMoto")
public class ModeloMoto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idmodelomoto;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "estado")
    private boolean estado;

    @ManyToOne
    @JoinColumn(name = "idmarcamoto")
    private MarcaMoto marcaMoto;

    public Long getIdmodelomoto() {
        return idmodelomoto;
    }

    public void setIdmodelomoto(Long idmodelomoto) {
        this.idmodelomoto = idmodelomoto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public MarcaMoto getMarcaMoto() {
        return marcaMoto;
    }

    public void setMarcaMoto(MarcaMoto marcaMoto) {
        this.marcaMoto = marcaMoto;
    }

    

}
