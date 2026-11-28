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

import com.mastermotos.mastermotos_back.entities.MarcaRespuesto;
import com.mastermotos.mastermotos_back.services.MarcaRepuestoService;


@RestController
@RequestMapping("/marcaRespuesto")
public class MarcaRespuestoController {

    private final MarcaRepuestoService marcaRepuestoService;
    public MarcaRespuestoController(MarcaRepuestoService marcaReService){
        this.marcaRepuestoService = marcaReService;
    }

    @PostMapping("/guardar")
    public ResponseEntity<Map<String, String>> guardar(@RequestBody MarcaRespuesto marcaRepuesto) {
    String mensaje = marcaRepuestoService.save(marcaRepuesto);
    return ResponseEntity.ok(
        Map.of("mensaje", mensaje)
    );}

    @GetMapping("/lista")
    public ResponseEntity<List<MarcaRespuesto>> Lista() {
        return ResponseEntity.ok(marcaRepuestoService.findAll());
    }
    @GetMapping("/listaActivas")
    public List<MarcaRespuesto> consultarActivas() {
    return marcaRepuestoService.findByEstadoTrue();
}
    
    @GetMapping("/buscarPorProveedor")
    public ResponseEntity<List<MarcaRespuesto>> buscarPorProveedor(
    @RequestParam("idproveedor") Long idproveedor) {
    return ResponseEntity.ok(
        marcaRepuestoService.findByProveedor(idproveedor)
    );
}

    @PutMapping("/actualizar")
    public ResponseEntity<MarcaRespuesto> UpdateEntity(@RequestBody MarcaRespuesto marRe) {
    return ResponseEntity.ok(this.marcaRepuestoService.Update(marRe));
    }

    @GetMapping("/buscarById")
    public ResponseEntity<MarcaRespuesto> findByIdEntity(@RequestParam("Id") Long marRe){
        return ResponseEntity.ok(this.marcaRepuestoService.findById(marRe));
    }

    @DeleteMapping("/eliminarById")
    public ResponseEntity <Map<String, String>> deleteById(@RequestParam("Id") Long marRe){
        Map<String, String> response = new HashMap<>();
            String mensaje = this.marcaRepuestoService.deleteById(marRe);
            response.put("mensaje", mensaje);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/eliminar")
    public ResponseEntity<Map<String, String>> Delete(@RequestParam("Id") Long categ) {
    Map<String, String> response = new HashMap<>();
    String mensaje = this.marcaRepuestoService.Delete(categ);
    response.put("mensaje", mensaje);
    return ResponseEntity.ok(response);
}
}
