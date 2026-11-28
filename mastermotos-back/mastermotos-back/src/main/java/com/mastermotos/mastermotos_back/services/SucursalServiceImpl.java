package com.mastermotos.mastermotos_back.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mastermotos.mastermotos_back.entities.Sucursal;
import com.mastermotos.mastermotos_back.entities.Usuario;
import com.mastermotos.mastermotos_back.repositories.SucursalRepository;
import com.mastermotos.mastermotos_back.repositories.UsuarioRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SucursalServiceImpl implements SucursalService {

    @Autowired
    private SucursalRepository sucursalRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    @Transactional
    public Sucursal save(Sucursal sucursal) {
        return sucursalRepository.save(sucursal);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Sucursal> findAll() {
        return sucursalRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Sucursal> ConsultarSucursal(String nombreUsuario) {
    Optional<Usuario> usu = usuarioRepository.findByNombreusuario(nombreUsuario);

    if (usu.isEmpty()) {
        throw new RuntimeException("Usuario no encontrado: " + nombreUsuario);
    }

    Set<Sucursal> sucursales = usu.get().getRoles().stream()
        .flatMap(role -> role.getSucursales().stream())
        .collect(Collectors.toSet()); // Evita duplicados

    return new ArrayList<>(sucursales);
    }

}
