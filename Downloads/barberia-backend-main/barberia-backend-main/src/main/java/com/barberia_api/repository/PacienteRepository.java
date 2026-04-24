package com.barberia_api.repository;

import com.barberia_api.model.Paciente; // 👈Importar Paciente
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    
    // Busca pacientes por parte del nombre (útil para buscadores en el frontend)
    List<Paciente> findByNombreContainingIgnoreCase(String nombre);
    
    // Busca un paciente por su teléfono
    Optional<Paciente> findByTelefono(String telefono);

    // Busca por DNI/Cédula (Muy importante en medicina)
    Optional<Paciente> findByDni(String dni);
}