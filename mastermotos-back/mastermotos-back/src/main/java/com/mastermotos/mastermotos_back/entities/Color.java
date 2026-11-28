package com.mastermotos.mastermotos_back.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "color")
public class Color {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idcolor;

    @Nonnull
    @Column(name = "nombre", nullable = false)
    private String nombre;
    
    public int getIdcolor() {
        return idcolor;
    }
    public void setIdcolor(int idcolor) {
        this.idcolor = idcolor;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
}
