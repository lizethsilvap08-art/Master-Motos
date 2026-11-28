package com.mastermotos.mastermotos_back.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.mastermotos.mastermotos_back.entities.MarcaMoto;
import com.mastermotos.mastermotos_back.repositories.MarcaMotoRepository;

@Service
public class MarcaMotoServiceImpl implements MarcaMotoService {

    private final MarcaMotoRepository marcaMotoRepository;
    public MarcaMotoServiceImpl(MarcaMotoRepository MarcaMoRepository){
        this.marcaMotoRepository = MarcaMoRepository;
    }

    @Override
    @Transactional
    public MarcaMoto save(MarcaMoto marcaMoto) {
        return marcaMotoRepository.save(marcaMoto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MarcaMoto> findAll() {
        return marcaMotoRepository.findAll();
    }

    @Override
    public MarcaMoto findById(Integer id) {
        return this.marcaMotoRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "La marca de moto con ID " + id + " no existe"
        ));
    }

    @Override
    public String deleteById(Integer id) {
         String resultado = null;
       boolean existe = this.marcaMotoRepository.existsById(id);
        System.out.println(existe);
        if (!existe) {
            resultado = "Marca de moto no encontrada";
        } else{
          this.marcaMotoRepository.deleteById(id);
          resultado = "Se elimino correctamente";
        }
        return resultado;
    }

    @Override 
        public MarcaMoto Update(MarcaMoto marcaMoto){
        boolean existe = this.marcaMotoRepository.existsById(marcaMoto.getIdmarcamoto());
        System.out.println(existe);
        if (!existe) {
            System.out.println("Ingreso");
            throw new RuntimeException("Marca de moto no encontrada");
         
        }
        return this.marcaMotoRepository.save(marcaMoto);
    }

    @Override
    public List<MarcaMoto> findByEstadoTrue() {
        return this.marcaMotoRepository.findByEstadoTrue();
    }

    @Override
    public String Delete(Integer id) {
        MarcaMoto existe = this.marcaMotoRepository.findById(id)
        .orElseThrow(()-> new RuntimeException("Marca de moto no encontrada"));
        existe.setEstado(false);
        marcaMotoRepository.save(existe);
        return "Marca de moto desactivada correctamente";
    }

}
