package com.barberia_api.controller;

import com.barberia_api.model.Cliente;
import com.barberia_api.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<Cliente> getAll() {
        return clienteService.listarTodos();
    }

    @PostMapping
    public Cliente create(@RequestBody Cliente cliente) {
        return clienteService.guardar(cliente);
    }
}