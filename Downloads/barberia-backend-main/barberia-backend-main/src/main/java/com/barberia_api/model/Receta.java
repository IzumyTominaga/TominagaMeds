package com.barberia_api.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "recetas")
public class Receta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "cita_id", nullable = false)
    private Cita cita;

    // Cambiamos 'descripcion' por estos dos para que el Service compile:
    @Column(columnDefinition = "TEXT")
    private String diagnostico; 

    @Column(columnDefinition = "TEXT")
    private String indicaciones;

    private LocalDateTime fechaEmision; // Cambiado a LocalDateTime y este nombre

    public Receta() {}

    // GETTERS Y SETTERS (Asegúrate de que se llamen así exactamente)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Cita getCita() { return cita; }
    public void setCita(Cita cita) { this.cita = cita; }
    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }
    public String getIndicaciones() { return indicaciones; }
    public void setIndicaciones(String indicaciones) { this.indicaciones = indicaciones; }
    public LocalDateTime getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDateTime fechaEmision) { this.fechaEmision = fechaEmision; }
}