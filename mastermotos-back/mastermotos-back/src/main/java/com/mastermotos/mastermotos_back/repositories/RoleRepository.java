package com.mastermotos.mastermotos_back.repositories;

import com.mastermotos.mastermotos_back.entities.Role;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RoleRepository extends JpaRepository<Role, Integer> {
    Optional<Role> findByNombrerole(String nombrerole);
    boolean existsByNombrerole(String nombrerole);
    boolean existsByNombreroleAndIdroleNot(String nombrerole, int idrole);

}
