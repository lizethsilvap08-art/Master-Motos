package com.mastermotos.mastermotos_back.services;

import java.util.List;

import com.mastermotos.mastermotos_back.entities.Producto;

public interface ProductoService {

    public Producto save(Producto producto);
    public List<Producto> findAll();
    List<Producto> findByEstadoTrue();
    public Producto findById(Long id);
    public String deleteById(Long id);
    public Producto Update(Producto producto);
    public String Delete(Long id);

}
