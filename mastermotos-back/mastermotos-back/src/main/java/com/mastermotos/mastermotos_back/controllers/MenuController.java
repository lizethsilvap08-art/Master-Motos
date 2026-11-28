package com.mastermotos.mastermotos_back.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mastermotos.mastermotos_back.entities.Modulo;
import com.mastermotos.mastermotos_back.services.MenuService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.security.core.Authentication;


@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;

    @GetMapping("/obtenerMenuPorUsuario")
    public List<Modulo> obtenerMenuPorNombreUsuario(Authentication authentication) {
        String nombreUsuario = authentication.getName(); // extraído del token
        return menuService.obtenerMenuPorUsuario(nombreUsuario);
    }
    

}
