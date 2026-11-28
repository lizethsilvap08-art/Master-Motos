package com.mastermotos.mastermotos_back.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mastermotos.mastermotos_back.entities.TipoProducto;

public interface TipoProductoRepository extends JpaRepository<TipoProducto,Long> {
    List<TipoProducto> findDistinctByCategoria_Idcategoria(int idcategoria);
}
