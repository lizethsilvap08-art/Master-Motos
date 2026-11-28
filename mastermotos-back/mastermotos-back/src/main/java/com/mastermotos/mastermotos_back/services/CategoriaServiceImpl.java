package com.mastermotos.mastermotos_back.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.mastermotos.mastermotos_back.entities.Categoria;
import com.mastermotos.mastermotos_back.repositories.CategoriaRepository;


@Service 
public class CategoriaServiceImpl implements CategoriaService{

    private final CategoriaRepository CategoriaRep;
    public CategoriaServiceImpl(CategoriaRepository categRepository){
        this.CategoriaRep = categRepository;
    }

    @Override 
    @Transactional
    public Categoria save(Categoria categoria) {
        return this.CategoriaRep.save(categoria);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Categoria> findAll() {
        return this.CategoriaRep.findAll();
    }

    @Override
    public Categoria findById(Integer id){
        return this.CategoriaRep.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "La categoría con ID " + id + " no existe"
        ));
    }

    @Override
    public String deleteById(Integer id) {
        String resultado = null;
       boolean existe = this.CategoriaRep.existsById(id);
        System.out.println(existe);
        if (!existe) {
            resultado = "Categoria no encontrada";
        } else{
          this.CategoriaRep.deleteById(id);
          resultado = "Se elimino correctamente";
        }
        return resultado;
    }

        @Override 
        public String Delete(Integer id){
        Categoria existe = this.CategoriaRep.findById(id)
        .orElseThrow(()-> new RuntimeException("Categoria no encontrada"));
        existe.setEstado(false);
        CategoriaRep.save(existe);
        return "Categoria desactivada correctamente";

        }

    @Override 
        public Categoria Update(Categoria categoria){
        boolean existe = this.CategoriaRep.existsById(categoria.getIdCategoria());
        System.out.println(existe);
        if (!existe) {
            System.out.println("Ingreso");
            throw new RuntimeException("Categoria no encontrada");
         
        }
        return this.CategoriaRep.save(categoria);
    }

    @Override
    public List<Categoria> findByEstadoTrue() {
        return this.CategoriaRep.findByEstadoTrue();
    }
}
