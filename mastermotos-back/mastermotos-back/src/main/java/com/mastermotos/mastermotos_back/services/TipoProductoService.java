package com.mastermotos.mastermotos_back.services;
import java.util.List;

import com.mastermotos.mastermotos_back.entities.TipoProducto;

public interface TipoProductoService {

    public String save(TipoProducto tipoProducto);
    public List<TipoProducto> findAll();
    public TipoProducto findById(Long id);
    public List<TipoProducto> findByCategoria(int idcategoria);
    public String deleteById(Long id);
    public TipoProducto Update(TipoProducto tipoProducto);

}
