package com.mastermotos.mastermotos_back.services;

import java.util.List;

import com.mastermotos.mastermotos_back.entities.Modulo;

public interface MenuService {

    public List<Modulo> obtenerMenuPorUsuario(String nombreUsuario);

}
