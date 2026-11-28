package com.mastermotos.mastermotos_back.services;

import java.util.List;

import com.mastermotos.mastermotos_back.entities.Color;

public interface ColorService {

    public Color save(Color color);
    public List<Color> findAll();
    public Color findById(Integer id);
    public String deleteById(Integer id);
    public Color Update(Color color);
}
