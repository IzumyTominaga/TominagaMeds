package com.barberia_api.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Entity
@Table(name = "cita")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha", nullable = false)
    // El formato ISO-8601 (con la 'T') es el estándar para navegadores y Java
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime fechaHora;

    @Column(name = "servicio_id", nullable = false)
    private Long servicio; 
    
    @Column(nullable = false)
    private BigDecimal precio = BigDecimal.ZERO;
    
    @Column(nullable = false)
    private String estado = "PENDIENTE";

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Column(name = "barberia_id")
    private Long barberiaId = 1L;

    public Cita() {}

    @PrePersist
    protected void onCreate() {
        if (this.estado == null || this.estado.isEmpty()) {
            this.estado = "PENDIENTE";
        }
        if (this.barberiaId == null) {
            this.barberiaId = 1L;
        }
    }

    // --- GETTERS Y SETTERS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }

    public Long getServicio() { return servicio; }
    public void setServicio(Long servicio) { this.servicio = servicio; }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Long getBarberiaId() { return barberiaId; }
    public void setBarberiaId(Long barberiaId) { this.barberiaId = barberiaId; }
}