package com.mastermotos.mastermotos_back.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.mastermotos.mastermotos_back.entities.Posicion;
import com.mastermotos.mastermotos_back.repositories.PosicionRepository;

@Service
public class PosicionServiceImpl implements PosicionService{

    private final PosicionRepository PosicionRep;
    public PosicionServiceImpl(PosicionRepository posicionRepository){
        this.PosicionRep = posicionRepository;
    }

    @Override
    @Transactional
    public Posicion save(Posicion posicion) {
        return this.PosicionRep.save(posicion);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Posicion> findAll() {
        return this.PosicionRep.findAll();
    }

    @Override
    public Posicion findById(Integer id) {
        return this.PosicionRep.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "La posicion con ID " + id + " no existe"
        ));
    }

    @Override
    public String deleteById(Integer id) {
        String resultado = null;
       boolean existe = this.PosicionRep.existsById(id);
        System.out.println(existe);
        if (!existe) {
            resultado = "Posicion no encontrada";
        } else{
          this.PosicionRep.deleteById(id);
          resultado = "Se elimino correctamente";
        }
        return resultado;
    }

    @Override
    public Posicion Update(Posicion posicion) {
        boolean existe = this.PosicionRep.existsById(posicion.getIdposicion());
        System.out.println(existe);
        if (!existe) {
            System.out.println("Ingreso");
            throw new RuntimeException("Posicion no encontrada");
         
        }
        return this.PosicionRep.save(posicion);
    }

}
