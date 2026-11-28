package com.mastermotos.mastermotos_back.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mastermotos.mastermotos_back.entities.Proveedor;

public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
    Proveedor findByIdproveedor(Long idproveedor);
    List<Proveedor> findByEstadoTrue();
}
