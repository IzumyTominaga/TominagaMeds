package com.barberia_api.service;

import com.barberia_api.model.Cita;
import com.barberia_api.model.Receta;
import com.barberia_api.repository.CitaRepository;
import com.barberia_api.repository.RecetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private RecetaRepository recetaRepository;

   
    @Transactional
    public Cita agendarCita(Cita nuevaCita) {

        // A. Validación de tiempo: No agendar en el pasado
        if (nuevaCita.getFechaHora().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("No se pueden agendar consultas en el pasado.");
        }

        // B. Validación de Doctor: ¿Está ocupado?
        boolean doctorOcupado = citaRepository.existsByDoctorIdAndFechaHora(
                nuevaCita.getDoctor().getId(),
                nuevaCita.getFechaHora()
        );
        if (doctorOcupado) {
            throw new IllegalStateException("El doctor ya tiene una consulta programada para esa hora.");
        }

        // C. Validación de Paciente: ¿Ya tiene otra cita a esa misma hora?
        boolean pacienteOcupado = citaRepository.existsByPacienteIdAndFechaHora(
                nuevaCita.getPaciente().getId(),
                nuevaCita.getFechaHora()
        );
        if (pacienteOcupado) {
            throw new IllegalStateException("El paciente ya tiene otra cita agendada a esta misma hora.");
        }

        // D. Respetar el estado enviado desde el frontend; si no viene, usar PROGRAMADA
        if (nuevaCita.getEstado() == null || nuevaCita.getEstado().isBlank()) {
            nuevaCita.setEstado("PROGRAMADA");
        }

        return citaRepository.save(nuevaCita);
    }

    
    @Transactional
    public Cita completarConsultaConReceta(Long citaId, String diagnostico, String indicaciones) {

        // 1. Verificar existencia de la cita
        Cita cita = citaRepository.findById(citaId)
                .orElseThrow(() -> new IllegalArgumentException("La cita no existe."));

        // 2. Evitar doble finalización
        if ("COMPLETADA".equals(cita.getEstado())) {
            throw new IllegalStateException("Esta consulta ya fue finalizada anteriormente.");
        }

        // 3. Crear la receta vinculada
        Receta nuevaReceta = new Receta();
        nuevaReceta.setDiagnostico(diagnostico);
        nuevaReceta.setIndicaciones(indicaciones);
        nuevaReceta.setFechaEmision(LocalDateTime.now());
        nuevaReceta.setCita(cita);
        recetaRepository.save(nuevaReceta);

        // 4. Actualizar estado de la cita
        cita.setEstado("COMPLETADA");
        return citaRepository.save(cita);
    }
    
    @Transactional
public void eliminarCita(Long citaId) {
    Cita cita = citaRepository.findById(citaId)
            .orElseThrow(() -> new IllegalArgumentException("La cita no existe."));

    // Si tiene receta asociada, la eliminamos primero para evitar error de FK
    Receta receta = recetaRepository.findByCitaId(citaId);
    if (receta != null) {
        recetaRepository.delete(receta);
    }

    citaRepository.delete(cita);
}
}