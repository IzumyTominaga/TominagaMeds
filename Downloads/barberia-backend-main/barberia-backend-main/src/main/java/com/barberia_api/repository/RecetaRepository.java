package com.barberia_api.repository;

import com.barberia_api.model.Receta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;

public interface RecetaRepository extends JpaRepository<Receta, Long> {
    
    // Este nombre ahora coincide con el DashboardController y la Entidad
    long countByFechaEmisionBetween(LocalDateTime inicio, LocalDateTime fin);

    Receta findByCitaId(Long citaId);
}