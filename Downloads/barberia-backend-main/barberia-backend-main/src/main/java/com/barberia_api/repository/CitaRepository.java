package com.barberia_api.repository;

import com.barberia_api.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {

    

    /**
     * Verifica si el doctor ya tiene una cita en esa fecha y hora exacta.
     */
    boolean existsByDoctorIdAndFechaHora(Long doctorId, LocalDateTime fechaHora);

    /**
     * Verifica si el paciente ya tiene una cita en esa fecha y hora exacta.
     */
    boolean existsByPacienteIdAndFechaHora(Long pacienteId, LocalDateTime fechaHora);


   

    /**
     * Cuenta el total de citas agendadas en un rango de tiempo (ej: hoy).
     */
    long countByFechaHoraBetween(LocalDateTime inicio, LocalDateTime fin);

    /**
     * Calcula la suma total de los precios de las citas completadas hoy.
     * Usamos JPQL para manejar la lógica de suma y filtro de estado.
     */
    @Query("SELECT SUM(c.precio) FROM Cita c WHERE c.fechaHora BETWEEN :inicio AND :fin AND c.estado = 'COMPLETADA'")
    BigDecimal calcularIngresosDelDia(@Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);

  
    @Query("SELECT COUNT(c) FROM Cita c WHERE c.fechaHora BETWEEN :inicio AND :fin AND c.estado = 'COMPLETADA'")
    long countCompletadasDelDia(@Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);
}