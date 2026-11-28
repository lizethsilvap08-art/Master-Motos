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

import com.mastermotos.mastermotos_back.entities.ModeloMoto;
import com.mastermotos.mastermotos_back.services.ModeloMotoService;


@RestController
@RequestMapping("/modeloMoto")
public class ModeloMotoController {

    private final ModeloMotoService modeloMotoService;
    public ModeloMotoController(ModeloMotoService modeloMoService){
        this.modeloMotoService = modeloMoService;
    }

    @PostMapping("/guardar")
    public ResponseEntity<Map<String, String>> guardar(@RequestBody ModeloMoto modeloMoto) {
    String mensaje = modeloMotoService.save(modeloMoto);
    return ResponseEntity.ok(
        Map.of("mensaje", mensaje)
    );}

    @GetMapping("/lista")
    public ResponseEntity<List<ModeloMoto>> Lista() {
        return ResponseEntity.ok(modeloMotoService.findAll());
    }
    
    @GetMapping("/listaActivas")
    public List<ModeloMoto> consultarActivas() {
    return modeloMotoService.findByEstadoTrue();
}

@GetMapping("/buscarPorMarcaMoto")
public ResponseEntity<List<ModeloMoto>> buscarPorMarcaMoto(
        @RequestParam("idmarcamoto") int idmarcamoto) {
    return ResponseEntity.ok(
        modeloMotoService.findByMarcaMoto(idmarcamoto)
    );
}

    @PutMapping("/actualizar")
    public ResponseEntity<ModeloMoto> UpdateEntity(@RequestBody ModeloMoto modeMo) {
    return ResponseEntity.ok(this.modeloMotoService.Update(modeMo));
    }
    
        @GetMapping("/buscarById")
    public ResponseEntity<ModeloMoto> findByIdEntity(@RequestParam("Id") Long modeMo){
        return ResponseEntity.ok(this.modeloMotoService.findById(modeMo));
    }

    @DeleteMapping("/eliminarById")
    public ResponseEntity <Map<String, String>> deleteById(@RequestParam("Id") Long modeMo){
        Map<String, String> response = new HashMap<>();
            String mensaje = this.modeloMotoService.deleteById(modeMo);
            response.put("mensaje", mensaje);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/eliminar")
    public ResponseEntity<Map<String, String>> Delete(@RequestParam("Id") Long modeMo) {
    Map<String, String> response = new HashMap<>();
    String mensaje = this.modeloMotoService.Delete(modeMo);
    response.put("mensaje", mensaje);
    return ResponseEntity.ok(response);
}

}
