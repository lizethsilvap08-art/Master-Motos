package com.mastermotos.mastermotos_back.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "sucursal")
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idsucursal;
    @Column(name = "nombresucursal")
    private String nombresucursal;
    @Column(name = "estado")
    private boolean estado;
    
    @ManyToMany(mappedBy = "sucursales")
    @JsonIgnore
    private List<Role> roles;

    public int getIdsucursal() {
        return idsucursal;
    }
    public void setIdsucursal(int idsucursal) {
        this.idsucursal = idsucursal;
    }
    public String getNombresucursal() {
        return nombresucursal;
    }
    public void setNombresucursal(String nombresucursal) {
        this.nombresucursal = nombresucursal;
    }
    public boolean isEstado() {
        return estado;
    }
    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    public List<Role> getRoles() {
        return roles;
    }
    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }

    
}
