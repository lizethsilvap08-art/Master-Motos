package com.mastermotos.mastermotos_back.services;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mastermotos.mastermotos_back.entities.Modulo;
import com.mastermotos.mastermotos_back.entities.Submodulo;
import com.mastermotos.mastermotos_back.entities.Usuario;
import com.mastermotos.mastermotos_back.repositories.UsuarioRepository;

@Service
public class MenuServiceImpl implements MenuService {

     @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Modulo> obtenerMenuPorUsuario(String nombreUsuario) {
    Usuario usuario = usuarioRepository.findByNombreusuario(nombreUsuario)
        .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

    Set<Submodulo> submodulosPermitidos = usuario.getRoles().stream()
        .flatMap(rol -> rol.getSubmodulos().stream())
        .collect(Collectors.toSet());

    Map<Modulo, List<Submodulo>> agrupado = submodulosPermitidos.stream()
        .collect(Collectors.groupingBy(Submodulo::getModulo));

    return agrupado.entrySet().stream()
        .map(entry -> {
            Modulo modulo = entry.getKey();
            modulo.setSubmodulos(entry.getValue());
            return modulo;
        }).collect(Collectors.toList());
    }

}
