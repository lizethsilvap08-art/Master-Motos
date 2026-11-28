package com.mastermotos.mastermotos_back.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mastermotos.mastermotos_back.entities.Usuario;
import com.mastermotos.mastermotos_back.repositories.UsuarioRepository;

@Service
public class JpaUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;	
    
    @Transactional(readOnly = true)
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Usuario> usuario = usuarioRepository.findByNombreusuario(username);

        if (usuario.isEmpty()) {
            throw new UsernameNotFoundException(String.format("Usuario %s no existe en el sistema", username));
        }

        Usuario user = usuario.orElseThrow();
        List<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getNombrerole()))
                .collect(Collectors.toList());
        return new User(user.getNombreusuario(), user.getPassword(),user.isEstado(), 
        true, true, true,
        authorities);
    }

}
