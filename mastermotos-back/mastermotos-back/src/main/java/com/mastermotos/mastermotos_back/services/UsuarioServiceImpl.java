package com.mastermotos.mastermotos_back.services;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.mastermotos.mastermotos_back.entities.Role;
import com.mastermotos.mastermotos_back.entities.Usuario;
import com.mastermotos.mastermotos_back.repositories.RoleRepository;
import com.mastermotos.mastermotos_back.repositories.UsuarioRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    @Override
    @Transactional
    public Usuario save(Usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
          Set<Role> rolesAsignados = new HashSet<>();
    for (Role role : usuario.getRoles()) {
        Role roleExistente = roleRepository.findById(role.getIdrole())  // Asegura que el rol existe en BD
            .orElseThrow(() -> new IllegalArgumentException("El rol con ID " + role.getIdrole() + " no existe."));
        rolesAsignados.add(roleExistente);
    }
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario findById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

}
