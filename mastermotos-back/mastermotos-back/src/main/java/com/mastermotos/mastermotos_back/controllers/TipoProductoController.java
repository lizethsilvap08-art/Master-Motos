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

import com.mastermotos.mastermotos_back.entities.TipoProducto;
import com.mastermotos.mastermotos_back.services.TipoProductoService;


@RestController
@RequestMapping("/tipoProducto")
public class TipoProductoController {

    private final TipoProductoService tipoProductoService;
    public TipoProductoController(TipoProductoService tipoProdService){
        this.tipoProductoService = tipoProdService;
    }

    @PostMapping("/guardar")
    public ResponseEntity<Map<String, String>> guardar(@RequestBody TipoProducto tipoProducto) {
    String mensaje = tipoProductoService.save(tipoProducto);
    return ResponseEntity.ok(
        Map.of("mensaje", mensaje)
    );}

    @GetMapping("/lista")
    public ResponseEntity<List<TipoProducto>> findAll() {
        return ResponseEntity.ok(tipoProductoService.findAll());
    }

    @GetMapping("/buscarPorCategoria")
public ResponseEntity<List<TipoProducto>> buscarPorCategoria(
        @RequestParam("idcategoria") int idcategoria) {

    return ResponseEntity.ok(
        tipoProductoService.findByCategoria(idcategoria)
    );
}

    @PutMapping("/actualizar")
    public ResponseEntity<TipoProducto> UpdateEntity(@RequestBody TipoProducto tipoProducto) {
    return ResponseEntity.ok(this.tipoProductoService.Update(tipoProducto));
    }

        @GetMapping("/buscarById")
    public ResponseEntity<TipoProducto> findById(@RequestParam("Id") Long tipoProducto){
        return ResponseEntity.ok(this.tipoProductoService.findById(tipoProducto));
    }

    @DeleteMapping("/eliminarById")
    public ResponseEntity <Map<String, String>> deleteById(@RequestParam("Id") Long tipoProducto){
        Map<String, String> response = new HashMap<>();
            String mensaje = this.tipoProductoService.deleteById(tipoProducto);
            response.put("mensaje", mensaje);
        return ResponseEntity.ok(response);
    }

}
