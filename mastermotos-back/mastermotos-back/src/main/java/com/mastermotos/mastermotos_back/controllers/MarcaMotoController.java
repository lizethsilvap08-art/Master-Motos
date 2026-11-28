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

import com.mastermotos.mastermotos_back.entities.MarcaMoto;
import com.mastermotos.mastermotos_back.services.MarcaMotoService;


@RestController
@RequestMapping("/marcaMoto")
public class MarcaMotoController {

    private final MarcaMotoService marcaMotoService;
    public MarcaMotoController(MarcaMotoService marcaMoService){
        this.marcaMotoService = marcaMoService;
    }

    @PostMapping("/guardar")
    public ResponseEntity<MarcaMoto> guardar(@RequestBody MarcaMoto marcaMoto) {
        return ResponseEntity.ok(marcaMotoService.save(marcaMoto));
    }

    @GetMapping("/lista")
    public ResponseEntity<List<MarcaMoto>> Lista() {
        return ResponseEntity.ok(marcaMotoService.findAll());
    }

    @GetMapping("/listaActivas")
    public List<MarcaMoto> consultarActivas() {
    return marcaMotoService.findByEstadoTrue();
}

    @PutMapping("/actualizar")
    public ResponseEntity<MarcaMoto> UpdateEntity(@RequestBody MarcaMoto marMo) {
    return ResponseEntity.ok(this.marcaMotoService.Update(marMo));
    }
    
        @GetMapping("/buscarById")
    public ResponseEntity<MarcaMoto> findByIdEntity(@RequestParam("Id") Integer marMo){
        return ResponseEntity.ok(this.marcaMotoService.findById(marMo));
    }

    @DeleteMapping("/eliminarById")
    public ResponseEntity <Map<String, String>> deleteById(@RequestParam("Id") Integer marMo){
        Map<String, String> response = new HashMap<>();
            String mensaje = this.marcaMotoService.deleteById(marMo);
            response.put("mensaje", mensaje);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/eliminar")
    public ResponseEntity<Map<String, String>> Delete(@RequestParam("Id") Integer marMo) {
    Map<String, String> response = new HashMap<>();
    String mensaje = this.marcaMotoService.Delete(marMo);
    response.put("mensaje", mensaje);
    return ResponseEntity.ok(response);
}
}
