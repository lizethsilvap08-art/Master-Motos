package com.mastermotos.mastermotos_back.services;

import java.util.List;

import com.mastermotos.mastermotos_back.entities.Posicion;

public interface PosicionService {

    public Posicion save(Posicion posicion);
    public List<Posicion> findAll();
    public Posicion findById(Integer id);
    public String deleteById(Integer id);
    public Posicion Update(Posicion posicion);

}
