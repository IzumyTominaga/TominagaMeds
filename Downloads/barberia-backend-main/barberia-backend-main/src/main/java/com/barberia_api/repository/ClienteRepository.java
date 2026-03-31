package com.barberia_api.repository;

import com.barberia_api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // Spring genera esto automáticamente: busca clientes por parte del nombre
    List<Cliente> findByNombreContainingIgnoreCase(String nombre);
    
    // Busca un cliente exacto por teléfono
    Cliente findByTelefono(String telefono);
}