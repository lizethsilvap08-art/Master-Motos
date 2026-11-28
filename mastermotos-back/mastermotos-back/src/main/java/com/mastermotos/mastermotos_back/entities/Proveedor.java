package com.mastermotos.mastermotos_back.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "proveedor")
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idproveedor;
    @Column(name = "nombre",unique = true)
    private String nombre;
    @Column(name = "estado")
    private boolean estado;
    
    @ManyToMany(mappedBy = "proveedor")
    @JsonIgnoreProperties(value = {"proveedor"}, allowSetters = true)
    private List<MarcaRespuesto> marcaRespuestos;

    public Long getIdproveedor() {
        return idproveedor;
    }
    public void setIdproveedor(Long idproveedor) {
        this.idproveedor = idproveedor;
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
    public List<MarcaRespuesto> getMarcaRespuestos() {
        return marcaRespuestos;
    }
    public void setMarcaRespuestos(List<MarcaRespuesto> marcaRespuestos) {
        this.marcaRespuestos = marcaRespuestos;
    }
    
}

