package com.mastermotos.mastermotos_back.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mastermotos.mastermotos_back.entities.MarcaRespuesto;

public interface MarcaRepuestoRepository extends JpaRepository<MarcaRespuesto,Long> {

    List<MarcaRespuesto> findByEstadoTrue();
    List<MarcaRespuesto> findDistinctByProveedor_IdproveedorAndEstadoTrue(Long idproveedor);

}
