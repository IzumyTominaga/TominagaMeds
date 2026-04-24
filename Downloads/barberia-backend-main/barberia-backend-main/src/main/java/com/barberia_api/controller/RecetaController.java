/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.barberia_api.controller;

import com.barberia_api.model.Receta;
import com.barberia_api.repository.RecetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author TommA
 */
@RestController
@RequestMapping("/api/v1/recetas")
@CrossOrigin(origins = "http://localhost:8383")
public class RecetaController {
    
    @Autowired
    private RecetaRepository repository; // Debes crear la interfaz RecetaRepository igual que las otras

    @PostMapping
    public ResponseEntity<Receta> crear(@RequestBody Receta receta) {
        return ResponseEntity.ok(repository.save(receta));
    }

    @GetMapping("/cita/{citaId}")
    public ResponseEntity<Receta> obtenerPorCita(@PathVariable Long citaId) {
        // Lógica para buscar la receta de una cita específica
        return ResponseEntity.ok(repository.findByCitaId(citaId));
    }
}