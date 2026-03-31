package com.barberia_api.repository;

import com.barberia_api.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional; // ¡No olvides este import!

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {

    // Este es el método que te está pidiendo el Service
    Optional<Cita> findByFechaHora(LocalDateTime fechaHora);

    @Query("SELECT SUM(c.precio) FROM Cita c WHERE c.fechaHora BETWEEN :inicio AND :fin AND c.estado = 'COMPLETADA'")
    BigDecimal calcularIngresosDelDia(@Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);
}