package com.mastermotos.mastermotos_back.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mastermotos.mastermotos_back.entities.Posicion;
import com.mastermotos.mastermotos_back.services.PosicionService;

@RestController
@RequestMapping("/posicion")
public class PosicionController {

    private final PosicionService posicionService;
    public PosicionController(PosicionService posicionService){
        this.posicionService = posicionService;
    }
    
    @PostMapping("/guardar")
    public ResponseEntity<Posicion> save(@RequestBody Posicion posicion) {
        if (posicion.getIdposicion()!=0) {
             return ResponseEntity.unprocessableEntity().build();
        }
        return ResponseEntity.ok(posicionService.save(posicion));
    }

    @GetMapping("/lista")
    public ResponseEntity<List<Posicion>> findAll() {
        return ResponseEntity.ok(posicionService.findAll());
    }

    @PutMapping("/actualizar")
    public ResponseEntity<Posicion> UpdateEntity(@RequestBody Posicion posicion) {
    return ResponseEntity.ok(this.posicionService.Update(posicion));
    }

        @GetMapping("/buscarById")
    public ResponseEntity<Posicion> findById(@RequestParam("Id") Integer posicion){
        return ResponseEntity.ok(this.posicionService.findById(posicion));
    }

    @DeleteMapping("/eliminarById")
    public ResponseEntity <Map<String, String>> deleteById(@RequestParam("Id") Integer posicion){
        Map<String, String> response = new HashMap<>();
            String mensaje = this.posicionService.deleteById(posicion);
            response.put("mensaje", mensaje);
        return ResponseEntity.ok(response);
    }

}
