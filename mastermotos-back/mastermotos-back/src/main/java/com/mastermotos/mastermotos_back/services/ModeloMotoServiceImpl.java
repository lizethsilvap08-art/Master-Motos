package com.mastermotos.mastermotos_back.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.mastermotos.mastermotos_back.entities.MarcaMoto;
import com.mastermotos.mastermotos_back.entities.ModeloMoto;
import com.mastermotos.mastermotos_back.repositories.MarcaMotoRepository;
import com.mastermotos.mastermotos_back.repositories.ModeloMotoRepository;

@Service
public class ModeloMotoServiceImpl implements ModeloMotoService {

    private final ModeloMotoRepository modeloMotoRepository;
    private final MarcaMotoRepository marcaMotoRepository;
    public ModeloMotoServiceImpl(ModeloMotoRepository modeloMoRepository,
        MarcaMotoRepository marcaMotoRepository){
        this.modeloMotoRepository = modeloMoRepository;
        this.marcaMotoRepository = marcaMotoRepository;
    }

    @Override
    @Transactional
    public String save(ModeloMoto modeloMoto) {
    if (modeloMoto.getMarcaMoto() == null) {
        return "Debe seleccionar una marca de moto";
    }

    MarcaMoto marcaMoBD = marcaMotoRepository
            .findById(modeloMoto.getMarcaMoto().getIdmarcamoto())
            .orElse(null);
    if (marcaMoBD == null) {
        return "La marca de moto no existe";
    }
    if (!marcaMoBD.isEstado()) {
        return "La marca de moto seleccionada está inactiva";
    }
    modeloMoto.setMarcaMoto(marcaMoBD);
    modeloMotoRepository.save(modeloMoto);
    return "Modelo de moto registrado correctamente";
    }

    @Override
    @Transactional(readOnly = true)
    public List<ModeloMoto> findAll() {
        return modeloMotoRepository.findAll();
    }
    
    @Override
@Transactional(readOnly = true)
public List<ModeloMoto> findByMarcaMoto(int idmarcamoto) {
    return this.modeloMotoRepository
        .findByMarcaMoto_IdmarcamotoAndEstadoTrue(idmarcamoto);
}

    @Override
    public List<ModeloMoto> findByEstadoTrue() {
       return this.modeloMotoRepository.findByEstadoTrue();
    }

    @Override
    public ModeloMoto findById(Long id) {
        return this.modeloMotoRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "El modelo de moto con ID " + id + " no existe"
        ));
    }

    @Override
    public String deleteById(Long id) {
         String resultado = null;
       boolean existe = this.modeloMotoRepository.existsById(id);
        System.out.println(existe);
        if (!existe) {
            resultado = "Modelo de moto no encontrado";
        } else{
          this.modeloMotoRepository.deleteById(id);
          resultado = "Se elimino correctamente";
        }
        return resultado;
    }

    @Override
    public ModeloMoto Update(ModeloMoto modeloMoto) {
        boolean existe = this.modeloMotoRepository.existsById(modeloMoto.getIdmodelomoto());
        System.out.println(existe);
        if (!existe) {
            System.out.println("Ingreso");
            throw new RuntimeException("Modelo de moto no encontrado");
         
        }
        return this.modeloMotoRepository.save(modeloMoto);
    }

    @Override
    public String Delete(Long id) {
       ModeloMoto existe = this.modeloMotoRepository.findById(id)
        .orElseThrow(()-> new RuntimeException("Modelo de moto no encontrado"));
        existe.setEstado(false);
        modeloMotoRepository.save(existe);
        return "Modelo de moto desactivado correctamente";
    }
}
