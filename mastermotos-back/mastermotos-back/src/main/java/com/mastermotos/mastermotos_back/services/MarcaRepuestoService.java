package com.mastermotos.mastermotos_back.services;

import java.util.List;

import com.mastermotos.mastermotos_back.entities.MarcaRespuesto;

public interface MarcaRepuestoService {
    public List<MarcaRespuesto> findAll();
    List<MarcaRespuesto> findByEstadoTrue();
    public String save(MarcaRespuesto marcaRepuesto);
    public MarcaRespuesto findById(Long id);
    public List<MarcaRespuesto> findByProveedor(Long idproveedor);
    public String deleteById(Long id);
    public MarcaRespuesto Update(MarcaRespuesto marcaRepuesto);
    public String Delete(Long id);
}
