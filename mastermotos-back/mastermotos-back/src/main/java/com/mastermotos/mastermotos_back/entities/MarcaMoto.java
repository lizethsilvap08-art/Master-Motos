package com.mastermotos.mastermotos_back.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "marcaMoto")
public class MarcaMoto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idmarcamoto;

    @Nonnull
    @Column(name = "nombre",unique = true)
    private String nombre;
    @Column(name = "estado")
    private boolean estado;
    
    public int getIdmarcamoto() {
        return idmarcamoto;
    }
    public void setIdmarcamoto(int idmarcamoto) {
        this.idmarcamoto = idmarcamoto;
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

    

}
