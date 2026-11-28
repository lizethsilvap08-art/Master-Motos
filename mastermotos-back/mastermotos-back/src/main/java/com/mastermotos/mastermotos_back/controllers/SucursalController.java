package com.mastermotos.mastermotos_back.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mastermotos.mastermotos_back.entities.Sucursal;
import com.mastermotos.mastermotos_back.services.SucursalService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/sucursal")
public class SucursalController {

    @Autowired
    private SucursalService sucursalService;

    @PostMapping("/guardar")
    public ResponseEntity<Sucursal> guardar(@RequestBody Sucursal sucursal) {
        return ResponseEntity.ok(sucursalService.save(sucursal));
    }

    @GetMapping("/lista")
    public ResponseEntity<List<Sucursal>> Lista() {
        return ResponseEntity.ok(sucursalService.findAll());
    }

    @GetMapping("/consultarSucursal")
    public ResponseEntity<List<Sucursal>> ConsultarSucursal(String nombreUsuario) {
        return ResponseEntity.ok(sucursalService.ConsultarSucursal(nombreUsuario));
    }
    
    

}
