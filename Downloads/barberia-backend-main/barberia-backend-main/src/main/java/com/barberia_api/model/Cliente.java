package com.barberia_api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "cliente")
@Data // Esto genera automáticamente los Getters y Setters
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String telefono;

    // --- EL CAMPO QUE FALTA ---
    @Column(name = "total_gastado", nullable = false)
    private BigDecimal totalGastado = BigDecimal.ZERO; 

    @Column(name = "barberia_id")
    private Long barberiaId = 1L;

    public Cliente() {}

    public Cliente(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.totalGastado = BigDecimal.ZERO;
        this.barberiaId = 1L;
    }
    public java.math.BigDecimal getTotalGastado() {
    return this.totalGastado != null ? this.totalGastado : java.math.BigDecimal.ZERO;
}

public void setTotalGastado(java.math.BigDecimal totalGastado) {
    this.totalGastado = totalGastado;
}
}