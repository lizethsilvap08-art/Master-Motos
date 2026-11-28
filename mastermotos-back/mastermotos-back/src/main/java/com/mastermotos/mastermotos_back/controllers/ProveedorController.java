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

import com.mastermotos.mastermotos_back.entities.Proveedor;
import com.mastermotos.mastermotos_back.services.ProveedorService;


@RestController
@RequestMapping("/proveedor")
public class ProveedorController {

    private final ProveedorService proveedorService;
    public ProveedorController(ProveedorService proveedorService){
        this.proveedorService = proveedorService;
    }

    @PostMapping("/guardar")
    public ResponseEntity<Map<String, String>> guardar(@RequestBody Proveedor proveedor) {
    String mensaje = proveedorService.save(proveedor);
    return ResponseEntity.ok(
    Map.of("mensaje", mensaje)
    );
    }

    @GetMapping("/lista")
    public ResponseEntity<List<Proveedor>> Lista() {
        return ResponseEntity.ok(proveedorService.findAll());
    }

    @GetMapping("/listaActivas")
    public List<Proveedor> consultarActivas() {
    return proveedorService.findByEstadoTrue();
}
    
    @PutMapping("/actualizar")
    public ResponseEntity<Proveedor> UpdateEntity(@RequestBody Proveedor proveedor) {
    return ResponseEntity.ok(this.proveedorService.Update(proveedor));
    }

        @GetMapping("/buscarById")
    public ResponseEntity<Proveedor> findByIdEntity(@RequestParam("Id") Long proveedor){
        return ResponseEntity.ok(this.proveedorService.findById(proveedor));
    }

    @DeleteMapping("/eliminarById")
    public ResponseEntity <Map<String, String>> deleteById(@RequestParam("Id") Long proveedor){
        Map<String, String> response = new HashMap<>();
            String mensaje = this.proveedorService.deleteById(proveedor);
            response.put("mensaje", mensaje);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/eliminar")
    public ResponseEntity<Map<String, String>> Delete(@RequestParam("Id") Long categ) {
    Map<String, String> response = new HashMap<>();
    String mensaje = this.proveedorService.Delete(categ);
    response.put("mensaje", mensaje);
    return ResponseEntity.ok(response);
}
}
