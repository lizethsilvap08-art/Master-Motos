package com.mastermotos.mastermotos_back.services;

import java.util.List;

import com.mastermotos.mastermotos_back.entities.Categoria;

public interface CategoriaService {

    public Categoria save(Categoria categoria);
    public List<Categoria> findAll();
    List<Categoria> findByEstadoTrue();
    public Categoria findById(Integer id);
    public String deleteById(Integer id);
    public Categoria Update(Categoria categoria);
    public String Delete(Integer id);
}
