package com.mastermotos.mastermotos_back.services;

import java.util.List;

import com.mastermotos.mastermotos_back.entities.Proveedor;

public interface ProveedorService {
    public List<Proveedor> findAll();
    List<Proveedor> findByEstadoTrue();
    public String save(Proveedor proveedor);
    public Proveedor findById(Long id);
    public String deleteById(Long id);
    public Proveedor Update(Proveedor proveedor);
    public String Delete(Long id);
}
