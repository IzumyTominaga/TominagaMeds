package com.barberia_api.controller;

import com.barberia_api.model.Doctor;
import com.barberia_api.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctores")
@CrossOrigin(origins = "http://localhost:8383")
public class DoctorController {

    @Autowired
    private DoctorRepository repository;

    @GetMapping
    public List<Doctor> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Doctor guardar(@RequestBody Doctor doctor) {
        return repository.save(doctor);
    }

    @PutMapping("/{id}")
    public Doctor editar(@PathVariable Long id, @RequestBody Doctor datos) {
        return repository.findById(id).map(d -> {
            d.setNombre(datos.getNombre());
            d.setEspecialidad(datos.getEspecialidad());
            d.setNumeroLicencia(datos.getNumeroLicencia());
            return repository.save(d);
        }).orElseThrow(() -> new RuntimeException("Doctor no encontrado"));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}