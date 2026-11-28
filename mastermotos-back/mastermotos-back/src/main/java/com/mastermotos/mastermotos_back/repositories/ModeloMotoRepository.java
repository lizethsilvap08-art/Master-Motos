package com.mastermotos.mastermotos_back.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mastermotos.mastermotos_back.entities.ModeloMoto;

public interface ModeloMotoRepository extends JpaRepository<ModeloMoto, Long> {

    List<ModeloMoto> findByEstadoTrue();
    List<ModeloMoto> findByMarcaMoto_IdmarcamotoAndEstadoTrue(int idmarcamoto);

}
