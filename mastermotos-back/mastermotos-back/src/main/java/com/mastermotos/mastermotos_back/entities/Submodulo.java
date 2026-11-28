package com.mastermotos.mastermotos_back.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "submodulo")
public class Submodulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idsubmodulo;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "estado")
    private boolean estado;
    @Column(name = "ruta")
    private String ruta;

    @ManyToOne
    @JoinColumn(name = "idmodulo")
    @JsonIgnore
    private Modulo modulo;

    @ManyToMany(mappedBy = "submodulos")
    @JsonIgnore
    private List<Role> roles;

    public int getIdsubmodulo() {
        return idsubmodulo;
    }

    public void setIdsubmodulo(int idsubmodulo) {
        this.idsubmodulo = idsubmodulo;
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

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public Modulo getModulo() {
        return modulo;
    }

    public void setModulo(Modulo modulo) {
        this.modulo = modulo;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }

}
