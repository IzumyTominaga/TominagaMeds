package com.barberia_api.service;

import com.barberia_api.model.Paciente;
import com.barberia_api.repository.PacienteRepository; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository; 
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }

    public Paciente guardar(Paciente paciente) {
     
        if (paciente.getDni() != null) {
            Optional<Paciente> existente = pacienteRepository.findByDni(paciente.getDni());
            if (existente.isPresent() && !existente.get().getId().equals(paciente.getId())) {
                throw new RuntimeException("Ya existe un paciente registrado con este DNI.");
            }
        }
        return pacienteRepository.save(paciente);
    }
    
    public void eliminar(Long id) {
        if (!pacienteRepository.existsById(id)) {
            throw new RuntimeException("El paciente no existe.");
        }
        pacienteRepository.deleteById(id);
    }

    public Optional<Paciente> buscarPorId(Long id) {
        return pacienteRepository.findById(id);
    }
}