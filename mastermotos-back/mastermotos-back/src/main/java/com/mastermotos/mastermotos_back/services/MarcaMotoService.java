package com.mastermotos.mastermotos_back.services;

import java.util.List;

import com.mastermotos.mastermotos_back.entities.MarcaMoto;

public interface MarcaMotoService {

    public MarcaMoto save(MarcaMoto marcaMoto);
    public List<MarcaMoto> findAll();
    List<MarcaMoto> findByEstadoTrue();
    public MarcaMoto findById(Integer id);
    public String deleteById(Integer id);
    public MarcaMoto Update(MarcaMoto marcaMoto);
    public String Delete(Integer id);

}
