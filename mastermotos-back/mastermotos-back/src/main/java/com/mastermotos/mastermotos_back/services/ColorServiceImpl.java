package com.mastermotos.mastermotos_back.services;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.mastermotos.mastermotos_back.entities.Color;
import com.mastermotos.mastermotos_back.repositories.ColorRepository;


@Service
public class ColorServiceImpl implements ColorService{

    private final ColorRepository ColorRep;
    public ColorServiceImpl(ColorRepository colorRepository){
        this.ColorRep = colorRepository;
    }

    @Override
    @Transactional
    public Color save(Color color) {
        return this.ColorRep.save(color);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Color> findAll() {
        return this.ColorRep.findAll();
    }

    @Override
    public Color findById(Integer id) {
       return this.ColorRep.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "El color con ID " + id + " no existe"
        ));
    }

    @Override
    public String deleteById(Integer id) {
        String resultado = null;
       boolean existe = this.ColorRep.existsById(id);
        System.out.println(existe);
        if (!existe) {
            resultado = "Color no encontrado";
        } else{
          this.ColorRep.deleteById(id);
          resultado = "Se elimino correctamente";
        }
        return resultado;
    }

    @Override
    public Color Update(Color color) {
        boolean existe = this.ColorRep.existsById(color.getIdcolor());
        System.out.println(existe);
        if (!existe) {
            System.out.println("Ingreso");
            throw new RuntimeException("Color no encontrado");
         
        }
        return this.ColorRep.save(color);
    }
}
