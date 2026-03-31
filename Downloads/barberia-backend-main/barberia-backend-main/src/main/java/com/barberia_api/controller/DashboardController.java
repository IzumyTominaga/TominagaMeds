package com.barberia_api.controller;

import com.barberia_api.repository.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    @Autowired
    private CitaRepository citaRepository;

    @GetMapping("/ingresos-hoy")
    public BigDecimal getIngresosHoy() {
        LocalDateTime inicio = LocalDate.now().atStartOfDay();
        LocalDateTime fin = inicio.plusDays(1);
        return citaRepository.calcularIngresosDelDia(inicio, fin);
    }
}