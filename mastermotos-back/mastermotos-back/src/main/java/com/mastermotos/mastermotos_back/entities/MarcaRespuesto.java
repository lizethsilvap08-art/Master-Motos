package com.mastermotos.mastermotos_back.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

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
@Table(name = "marcaRepuesto")
public class MarcaRespuesto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idmarcarepuesto;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "estado")
    private boolean estado;

    @ManyToMany
    @JoinTable(name = "proveedor_marca",joinColumns = @JoinColumn(name = "idmarcarepuesto")
    ,inverseJoinColumns = @JoinColumn(name = "idproveedor"),
    uniqueConstraints = @UniqueConstraint(columnNames = {"idmarcarepuesto","idproveedor"}))
    @JsonIgnoreProperties(value = {"marcaRespuestos"}, allowSetters = true)
    private List<Proveedor> proveedor;

    public Long getIdmarcarepuesto() {
        return idmarcarepuesto;
    }

    public void setIdmarcarepuesto(Long idmarcarepuesto) {
        this.idmarcarepuesto = idmarcarepuesto;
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

    
    public List<Proveedor> getProveedor() {
        return proveedor;
    }

    public void setProveedor(List<Proveedor> proveedor) {
        this.proveedor = proveedor;
    }
}
