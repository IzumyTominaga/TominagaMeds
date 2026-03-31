package com.barberia_api.model;

import java.math.BigDecimal;

public class ReporteCaja {
    private BigDecimal totalCaja;
    private BigDecimal pagoBarberos;
    private BigDecimal gananciaLocal;

    // Constructor vacío (necesario para Spring)
    public ReporteCaja() {}

    // Este es el constructor que te pide "cambiar"
    public ReporteCaja(BigDecimal totalCaja, BigDecimal pagoBarberos, BigDecimal gananciaLocal) {
        this.totalCaja = totalCaja;
        this.pagoBarberos = pagoBarberos;
        this.gananciaLocal = gananciaLocal;
    }

    // Getters y Setters
    public BigDecimal getTotalCaja() { return totalCaja; }
    public void setTotalCaja(BigDecimal totalCaja) { this.totalCaja = totalCaja; }

    public BigDecimal getPagoBarberos() { return pagoBarberos; }
    public void setPagoBarberos(BigDecimal pagoBarberos) { this.pagoBarberos = pagoBarberos; }

    public BigDecimal getGananciaLocal() { return gananciaLocal; }
    public void setGananciaLocal(BigDecimal gananciaLocal) { this.gananciaLocal = gananciaLocal; }
}