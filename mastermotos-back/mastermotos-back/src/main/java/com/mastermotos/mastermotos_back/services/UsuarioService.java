package com.mastermotos.mastermotos_back.services;

import java.util.List;
import com.mastermotos.mastermotos_back.entities.Usuario;

public interface UsuarioService {

    List<Usuario> findAll();
    Usuario save(Usuario usuario);
    Usuario findById(Long id);

}
