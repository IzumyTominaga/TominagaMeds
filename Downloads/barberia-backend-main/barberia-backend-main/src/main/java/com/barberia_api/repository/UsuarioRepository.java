package com.barberia_api.repository;

import com.barberia_api.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Esto es vital para el Login: busca al usuario por su nombre
    Optional<Usuario> findByUsername(String username);
}

