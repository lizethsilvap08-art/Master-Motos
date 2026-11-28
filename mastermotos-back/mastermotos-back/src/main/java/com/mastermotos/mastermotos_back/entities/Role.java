package com.mastermotos.mastermotos_back.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idrole;

    @Column(name = "nombrerole",unique = true)
    private String nombrerole;
    @Column(name = "estado")
    private boolean estado;

    @ManyToMany
    @JoinTable(name = "permisos_role",joinColumns = @JoinColumn(name = "idrole"),inverseJoinColumns = @JoinColumn(name = "idsubmodulo"),
    uniqueConstraints = @UniqueConstraint(columnNames = {"idrole","idsubmodulo"}))
    private List<Submodulo> submodulos;

    @ManyToMany
    @JoinTable(
    name = "roles_sucursal",
    joinColumns = @JoinColumn(name = "idrole"),
    inverseJoinColumns = @JoinColumn(name = "idsucursal"),
    uniqueConstraints = @UniqueConstraint(columnNames = {"idrole", "idsucursal"})
    )
    private List<Sucursal> sucursales;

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

    public int getIdrole() {
        return idrole;
    }

    public void setIdrole(int idrole) {
        this.idrole = idrole;
    }

    public String getNombrerole() {
        return nombrerole;
    }

    public void setNombrerole(String nombrerole) {
        this.nombrerole = nombrerole;
    }

    public Role() {
    }

    public Role(String nombrerole) {
        this.nombrerole = nombrerole;
    }

    public List<Sucursal> getSucursales() {
        return sucursales;
    }

    public void setSucursales(List<Sucursal> sucursales) {
        this.sucursales = sucursales;
    }

}
