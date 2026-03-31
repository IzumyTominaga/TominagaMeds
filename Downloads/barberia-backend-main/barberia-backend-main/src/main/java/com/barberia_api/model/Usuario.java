package com.barberia_api.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    private String rol; // Ejemplo: "ADMIN", "BARBERO"

    @Column(name = "barberia_id")
    private Long barberiaId = 1L;

    private LocalDateTime creado;

    public Usuario() {
        this.creado = LocalDateTime.now();
    }

    public Usuario(String username, String password, String rol, Long barberiaId) {
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.barberiaId = (barberiaId != null) ? barberiaId : 1L;
        this.creado = LocalDateTime.now();
    }

    // --- GETTERS Y SETTERS ---
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public Long getBarberiaId() { return barberiaId; }
    public void setBarberiaId(Long barberiaId) { this.barberiaId = barberiaId; }
    public LocalDateTime getCreado() { return creado; }
}