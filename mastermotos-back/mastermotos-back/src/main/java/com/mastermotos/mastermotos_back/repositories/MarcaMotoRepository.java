package com.mastermotos.mastermotos_back.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mastermotos.mastermotos_back.entities.MarcaMoto;

public interface MarcaMotoRepository extends JpaRepository<MarcaMoto, Integer> {

    List<MarcaMoto> findByEstadoTrue();

}
