package com.mastermotos.mastermotos_back.services;

import java.util.List;

import com.mastermotos.mastermotos_back.entities.ModeloMoto;

public interface ModeloMotoService {

    public String save(ModeloMoto modeloMoto);
    public List<ModeloMoto> findAll();
    List<ModeloMoto> findByEstadoTrue();
    public ModeloMoto findById(Long id);
    public List<ModeloMoto> findByMarcaMoto(int idmarcamoto);
    public String deleteById(Long id);
    public ModeloMoto Update(ModeloMoto modeloMoto);
    public String Delete(Long id);

}
