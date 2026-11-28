package com.mastermotos.mastermotos_back.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "posicion")
public class Posicion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idposicion;

    @Nonnull
    @Column(name = "nombre", nullable = false)
    private String nombre;
    
    public int getIdposicion() {
        return idposicion;
    }
    public void setIdposicion(int idposicion) {
        this.idposicion = idposicion;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
}
