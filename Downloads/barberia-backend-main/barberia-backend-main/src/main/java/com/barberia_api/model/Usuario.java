package com.barberia_api.model; // Luego puedes refactorizar el nombre del paquete si gustas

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

    private String rol; // Ejemplo: "ADMIN", "MEDICO", "RECEPCION"

    @Column(name = "clinica_id")
    private Long clinicaId = 1L;

    private LocalDateTime creado;

    public Usuario() {
        this.creado = LocalDateTime.now();
    }

    // Constructor actualizado para Consultorio Médico
    public Usuario(String username, String password, String rol, Long clinicaId) {
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.clinicaId = (clinicaId != null) ? clinicaId : 1L;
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
    
    public Long getClinicaId() { return clinicaId; }
    public void setClinicaId(Long clinicaId) { this.clinicaId = clinicaId; }
    
    public LocalDateTime getCreado() { return creado; }
}