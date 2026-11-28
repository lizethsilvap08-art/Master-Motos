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
@Table(name = "tipoProducto")
public class TipoProducto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idtipoproducto;
    @Column(name = "nombre")
    private String nombre;

    @ManyToMany
    @JoinTable(name = "categoria_producto",joinColumns = @JoinColumn(name = "idtipoproducto")
    ,inverseJoinColumns = @JoinColumn(name = "idcategoria"),
    uniqueConstraints = @UniqueConstraint(columnNames = {"idtipoproducto","idcategoria"}))
    @JsonIgnoreProperties(value = {"tipoProducto"}, allowSetters = true)
    private List<Categoria> categoria;

    public Long getIdtipoproducto() {
        return idtipoproducto;
    }

    public void setIdtipoproducto(Long idtipoproducto) {
        this.idtipoproducto = idtipoproducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Categoria> getCategoria() {
        return categoria;
    }

    public void setCategoria(List<Categoria> categoria) {
        this.categoria = categoria;
    }

}
