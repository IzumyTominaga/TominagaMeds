package com.barberia_api.repository;

import com.barberia_api.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Método vital para la seguridad
    Optional<Usuario> findByUsername(String username);
}