package com.mastermotos.mastermotos_back.repositories;
import com.mastermotos.mastermotos_back.entities.Usuario;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    //Usuario findByNombreusuario(String nombreusuario);
    boolean existsByNombreusuario(String nombreusuario);
    boolean existsByEmail(String email);
    boolean existsByNombreusuarioOrEmail(String nombreusuario, String email);
    boolean existsByNombreusuarioAndIdusuarioNot(String nombreusuario, int idusuario);
    boolean existsByEmailAndIdusuarioNot(String email, int idusuario);
    boolean existsByNombreusuarioAndEmailAndIdusuarioNot(String nombreusuario, String email, int idusuario);
    boolean existsByNombreusuarioAndEmail(String nombreusuario, String email);
    Optional<Usuario> findByNombreusuario(String nombreusuario);
    @EntityGraph(attributePaths = {"roles", "roles.sucursales"})
    Optional<Usuario> findWithSucursalesByNombreusuario(String nombreusuario);
}
