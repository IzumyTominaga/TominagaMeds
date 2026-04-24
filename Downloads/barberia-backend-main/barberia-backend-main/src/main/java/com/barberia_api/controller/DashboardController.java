package com.barberia_api.controller;

import com.barberia_api.repository.CitaRepository;
import com.barberia_api.repository.RecetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap; // Cambiado para mayor seguridad
import java.util.Map;
import org.springframework.http.ResponseEntity;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private RecetaRepository recetaRepository;

    @GetMapping("/resumen-hoy")
    public ResponseEntity<Map<String, Object>> getResumenHoy() {
        LocalDateTime inicio = LocalDate.now().atStartOfDay();
        LocalDateTime fin = inicio.plusDays(1);

        // Obtenemos los datos de los repositorios
        BigDecimal ingresos = citaRepository.calcularIngresosDelDia(inicio, fin);
        long citasTotales = citaRepository.countByFechaHoraBetween(inicio, fin);
        long citasCompletadas = citaRepository.countCompletadasDelDia(inicio, fin);
        
        // Usamos un HashMap manual para evitar errores de null con Map.of
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("fecha", LocalDate.now().toString());
        respuesta.put("ingresosHoy", ingresos != null ? ingresos : BigDecimal.ZERO);
        respuesta.put("citasAgendadas", citasTotales);
        respuesta.put("consultasFinalizadas", citasCompletadas);
        respuesta.put("pendientes", (citasTotales - citasCompletadas));
        
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/recetas-hoy")
    public ResponseEntity<Map<String, Long>> getRecetasHoy() {
        LocalDateTime inicio = LocalDate.now().atStartOfDay();
        LocalDateTime fin = inicio.plusDays(1);
        
        long totalRecetas = recetaRepository.countByFechaEmisionBetween(inicio, fin);
        return ResponseEntity.ok(Map.of("totalRecetasEmitidas", totalRecetas));
    }
}