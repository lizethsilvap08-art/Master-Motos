package com.mastermotos.mastermotos_back.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "modulo")
public class Modulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idmodulo;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "estado")
    private boolean estado;

    @OneToMany(mappedBy = "modulo")
    private List<Submodulo> submodulos;

    public int getIdmodulo() {
        return idmodulo;
    }

    public void setIdmodulo(int idmodulo) {
        this.idmodulo = idmodulo;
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

    public List<Submodulo> getSubmodulos() {
        return submodulos;
    }

    public void setSubmodulos(List<Submodulo> submodulos) {
        this.submodulos = submodulos;
    }

}
