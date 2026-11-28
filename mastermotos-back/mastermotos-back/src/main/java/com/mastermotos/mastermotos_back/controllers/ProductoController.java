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

import com.mastermotos.mastermotos_back.entities.Producto;
import com.mastermotos.mastermotos_back.services.ProductoService;

@RestController
@RequestMapping("/producto")
public class ProductoController {

    private final ProductoService productoService;
    public ProductoController(ProductoService productoService){
        this.productoService = productoService;
    }
    
    @PostMapping("/guardar")
    public ResponseEntity<Producto> save(@RequestBody Producto producto) {
        if (producto.getIdProducto()!=null) {
             return ResponseEntity.unprocessableEntity().build();
        }
        return ResponseEntity.ok(productoService.save(producto));
    }

    @GetMapping("/lista")
    public ResponseEntity<List<Producto>> findAll() {
        return ResponseEntity.ok(productoService.findAll());
    }

    @GetMapping("/listaActivas")
    public List<Producto> consultarActivas() {
    return productoService.findByEstadoTrue();
}

    @PutMapping("/actualizar")
    public ResponseEntity<Producto> UpdateEntity(@RequestBody Producto producto) {
    return ResponseEntity.ok(this.productoService.Update(producto));
    }

        @GetMapping("/buscarById")
    public ResponseEntity<Producto> findById(@RequestParam("Id") Long producto){
        return ResponseEntity.ok(this.productoService.findById(producto));
    }

    @DeleteMapping("/eliminarById")
    public ResponseEntity <Map<String, String>> deleteById(@RequestParam("Id") Long producto){
        Map<String, String> response = new HashMap<>();
            String mensaje = this.productoService.deleteById(producto);
            response.put("mensaje", mensaje);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/eliminar")
    public ResponseEntity<Map<String, String>> Delete(@RequestParam("Id") Long producto) {
    Map<String, String> response = new HashMap<>();
    String mensaje = this.productoService.Delete(producto);
    response.put("mensaje", mensaje);
    return ResponseEntity.ok(response);
}
}
