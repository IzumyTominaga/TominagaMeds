package com.barberia_api.controller;

import com.barberia_api.model.Paciente; //  Cambiado de Cliente a Paciente
import com.barberia_api.service.PacienteService; // Cambiado de ClienteService a PacienteService
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/pacientes") //  URL actualizada a /pacientes
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public List<Paciente> getAll() {
        return pacienteService.listarTodos();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Paciente paciente) {
        try {
            Paciente guardado = pacienteService.guardar(paciente);
            return ResponseEntity.ok(guardado);
        } catch (RuntimeException e) {
            // Esto captura el error de "DNI ya existe" que pusimos en el Service
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            pacienteService.eliminar(id);
            return ResponseEntity.ok("Paciente eliminado correctamente");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}