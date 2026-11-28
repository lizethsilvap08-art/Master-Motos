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
@Table(name = "categoria")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idcategoria;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "estado")
    private boolean estado;

    @ManyToMany(mappedBy = "categoria")
    @JsonIgnoreProperties(value = {"categoria"}, allowSetters = true)
    private List<TipoProducto> tipoProducto;
    
    public int getIdCategoria() {
        return idcategoria;
    }
    public void setIdCategoria(int idcategoria) {
        this.idcategoria = idcategoria;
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

    public List<TipoProducto> getTipoProducto() {
        return tipoProducto;
    }
    public void setTipoProducto(List<TipoProducto> tipoProducto) {
        this.tipoProducto = tipoProducto;
    }


}
