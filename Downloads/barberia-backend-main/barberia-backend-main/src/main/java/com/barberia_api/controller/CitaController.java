package com.barberia_api.controller;

import com.barberia_api.model.Cita;
import com.barberia_api.repository.CitaRepository;
import com.barberia_api.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/citas")
@CrossOrigin(origins = "http://localhost:8383")
public class CitaController {

    @Autowired
    private CitaService citaService;
    
    @Autowired
    private CitaRepository citaRepository;

    @GetMapping
    public ResponseEntity<List<Cita>> listarTodas() {
        return ResponseEntity.ok(citaRepository.findAll(Sort.by(Sort.Direction.ASC, "fechaHora")));
    }

    @PostMapping
    public ResponseEntity<?> crearCita(@RequestBody Cita nuevaCita) {
        try {
            Cita guardada = citaService.agendarCita(nuevaCita);
            return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // NUEVO: Método para finalizar consulta y crear receta
    @PostMapping("/{id}/completar")
    public ResponseEntity<?> completarCita(@PathVariable Long id, @RequestBody Map<String, String> datos) {
        try {
            String diag = datos.get("diagnostico");
            String indic = datos.get("indicaciones");
            Cita completada = citaService.completarConsultaConReceta(id, diag, indic);
            return ResponseEntity.ok(completada);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

   @DeleteMapping("/{id}")
public ResponseEntity<?> cancelarCita(@PathVariable Long id) {
    try {
        citaService.eliminarCita(id);
        return ResponseEntity.ok(Map.of("mensaje", "Cita eliminada con éxito"));
    } catch (IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
    } catch (Exception e) {
        return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
    }
}
}