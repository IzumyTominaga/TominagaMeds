package com.barberia_api.service;

import com.barberia_api.model.Cita;
import com.barberia_api.repository.CitaRepository;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    // =========================================================================
    // 🛡️ DEFENSA 1: CREACIÓN SEGURA DE CITAS
    // =========================================================================
    @Transactional
    public Cita agendarCita(Cita nuevaCita) {
        
        // 1. Bloqueo de precios negativos (Anti-robo)
      
          if (nuevaCita.getPrecio() != null && nuevaCita.getPrecio().compareTo(BigDecimal.ZERO) < 0) {
    throw new IllegalArgumentException("El precio no puede ser negativo. ¡Buen intento!");
}
        // 2. Bloqueo de viajes en el tiempo (Opcional, pero recomendado)
        if (nuevaCita.getFechaHora() != null && nuevaCita.getFechaHora().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("No puedes agendar citas en el pasado.");
        }

        // 3. Bloqueo de sobreescritura de horarios (Ataque de colisión)
        Optional<Cita> citaExistente = citaRepository.findByFechaHora(nuevaCita.getFechaHora());
        if (citaExistente.isPresent()) {
            // Si encuentra una cita a esa misma hora, aborta la operación inmediatamente
            throw new IllegalStateException("Este horario ya está reservado por otro cliente.");
        }

        // Forzamos el estado a PENDIENTE por seguridad, sin importar qué envíe el frontend
        nuevaCita.setEstado("PENDIENTE");
        
        return citaRepository.save(nuevaCita);
    }

    // =========================================================================
    // 🛡️ DEFENSA 2: COBRO SEGURO Y ÚNICO
    // =========================================================================
    @Transactional
    public Cita completarCita(Long id) {
        
        // 1. Buscamos la cita. Si no existe, lanzamos error en vez de colapsar.
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("La cita solicitada no existe."));

        // 2. Bloqueo de cobro doble (Idempotencia)
        if ("COMPLETADA".equals(cita.getEstado())) {
            throw new IllegalStateException("Esta cita ya fue marcada como completada anteriormente.");
        }

        // Aquí podrías agregar lógica extra de forma segura (ej. sumar "totalGastado" al Cliente)
        // cliente.setTotalGastado(cliente.getTotalGastado() + cita.getPrecio());
        // clienteRepository.save(cliente);

        // 3. Cambiamos el estado y guardamos
        cita.setEstado("COMPLETADA");
        return citaRepository.save(cita);
    }
}