package com.mastermotos.mastermotos_back.services;

import java.util.List;

import com.mastermotos.mastermotos_back.entities.Sucursal;

public interface SucursalService {

     public Sucursal save(Sucursal sucursal);
     public List<Sucursal> findAll();
     public List<Sucursal> ConsultarSucursal(String nombreUsuario);

}
