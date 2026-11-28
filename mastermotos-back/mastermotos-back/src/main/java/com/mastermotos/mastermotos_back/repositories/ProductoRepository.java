package com.mastermotos.mastermotos_back.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mastermotos.mastermotos_back.entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto,Long> {

    List<Producto> findByEstadoTrue();
}
