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

import com.mastermotos.mastermotos_back.entities.Categoria;
import com.mastermotos.mastermotos_back.services.CategoriaService;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService categoriaService;
    public CategoriaController(CategoriaService categService){
        this.categoriaService = categService;
    }
    
    @PostMapping("/guardar")
    public ResponseEntity<Categoria> save(@RequestBody Categoria categoria) {
        if (categoria.getIdCategoria()!=0) {
             return ResponseEntity.unprocessableEntity().build();
        }
        return ResponseEntity.ok(categoriaService.save(categoria));
    }

    @GetMapping("/lista")
    public ResponseEntity<List<Categoria>> findAll() {
        return ResponseEntity.ok(categoriaService.findAll());
    }

    @GetMapping("/listaActivas")
    public List<Categoria> consultarActivas() {
    return categoriaService.findByEstadoTrue();
}

    @PutMapping("/actualizar")
    public ResponseEntity<Categoria> UpdateEntity(@RequestBody Categoria categ) {
    return ResponseEntity.ok(this.categoriaService.Update(categ));
    }

        @GetMapping("/buscarById")
    public ResponseEntity<Categoria> findById(@RequestParam("Id") Integer categ){
        return ResponseEntity.ok(this.categoriaService.findById(categ));
    }

    @DeleteMapping("/eliminarById")
    public ResponseEntity <Map<String, String>> deleteById(@RequestParam("Id") Integer categ){
        Map<String, String> response = new HashMap<>();
            String mensaje = this.categoriaService.deleteById(categ);
            response.put("mensaje", mensaje);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/eliminar")
    public ResponseEntity<Map<String, String>> Delete(@RequestParam("Id") Integer categ) {
    Map<String, String> response = new HashMap<>();
    String mensaje = this.categoriaService.Delete(categ);
    response.put("mensaje", mensaje);
    return ResponseEntity.ok(response);
}
}
