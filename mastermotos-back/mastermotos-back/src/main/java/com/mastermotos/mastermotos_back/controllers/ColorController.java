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

import com.mastermotos.mastermotos_back.entities.Color;
import com.mastermotos.mastermotos_back.services.ColorService;

@RestController
@RequestMapping("/color")
public class ColorController {

    private final ColorService colorService;
    public ColorController(ColorService colorService){
        this.colorService = colorService;
    }
    
    @PostMapping("/guardar")
    public ResponseEntity<Color> save(@RequestBody Color color) {
        if (color.getIdcolor()!=0) {
             return ResponseEntity.unprocessableEntity().build();
        }
        return ResponseEntity.ok(colorService.save(color));
    }

    @GetMapping("/lista")
    public ResponseEntity<List<Color>> findAll() {
        return ResponseEntity.ok(colorService.findAll());
    }

    @PutMapping("/actualizar")
    public ResponseEntity<Color> UpdateEntity(@RequestBody Color color) {
    return ResponseEntity.ok(this.colorService.Update(color));
    }

        @GetMapping("/buscarById")
    public ResponseEntity<Color> findById(@RequestParam("Id") Integer color){
        return ResponseEntity.ok(this.colorService.findById(color));
    }

    @DeleteMapping("/eliminarById")
    public ResponseEntity <Map<String, String>> deleteById(@RequestParam("Id") Integer color){
        Map<String, String> response = new HashMap<>();
            String mensaje = this.colorService.deleteById(color);
            response.put("mensaje", mensaje);
        return ResponseEntity.ok(response);
    }

}
