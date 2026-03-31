package com.barberia_api.controller;

import com.barberia_api.model.Cita;
import com.barberia_api.repository.CitaRepository;
// Si usas CitaService para tu lógica de negocio (como mencionaste al principio), 
// puedes inyectarlo en lugar del Repository. Aquí uso el Repository para mantenerlo directo.
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/citas")
public class CitaController {

    @Autowired
    private CitaRepository citaRepository;

    // =========================================================================
    // 🛡️ 1. OBTENER CITAS (DEFENSA ANTI-COLAPSO CON PAGINACIÓN)
    // =========================================================================
    @GetMapping
    public ResponseEntity<Page<Cita>> listarCitas(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size) {
        
        // Ordenamos las citas por fecha (las más recientes/futuras primero)
        // y limitamos el tamaño de la respuesta a "size" (50 por defecto).
        Pageable paginacion = PageRequest.of(page, size, Sort.by("fechaHora").descending());
        
        // findAll(Pageable) es un método nativo de JpaRepository
        Page<Cita> citas = citaRepository.findAll(paginacion);
        
        return ResponseEntity.ok(citas);
    }

    // =========================================================================
    // 2. AGENDAR NUEVA CITA
    // =========================================================================
    @PostMapping
    public ResponseEntity<Cita> agendarCita(@RequestBody Cita nuevaCita) {
        // (Nota: Si tu CitaService maneja la validación de que no se crucen 
        // los horarios, deberías llamar a citaService.agendar(nuevaCita) aquí)
        Cita citaGuardada = citaRepository.save(nuevaCita);
        return ResponseEntity.ok(citaGuardada);
    }

    // =========================================================================
    // 3. COMPLETAR CITA (COBRAR)
    // =========================================================================
    @PutMapping("/{id}/completar")
    public ResponseEntity<?> completarCita(@PathVariable Long id) {
        Optional<Cita> citaOpt = citaRepository.findById(id);
        
        if (citaOpt.isPresent()) {
            Cita cita = citaOpt.get();
            cita.setEstado("COMPLETADA");
            
            // (Nota: Si tu CitaService actualiza el "totalGastado" del cliente, 
            // haz esa llamada aquí antes de guardar).
            citaRepository.save(cita);
            
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // =========================================================================
    // 4. ELIMINAR CITA
    // =========================================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCita(@PathVariable Long id) {
        if (citaRepository.existsById(id)) {
            citaRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}