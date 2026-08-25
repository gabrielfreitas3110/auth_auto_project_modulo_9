package com.quickcoders.auth_auto_project_modulo_9.repository;

import com.quickcoders.auth_auto_project_modulo_9.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // AULA - PASSO 5: e exatamente este metodo que o UserDetailsService vai chamar
    // dentro de loadUserByUsername(email).
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
