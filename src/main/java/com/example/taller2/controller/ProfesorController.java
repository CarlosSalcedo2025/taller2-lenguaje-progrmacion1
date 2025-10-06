package com.example.taller2.controller;


import com.example.taller2.model.Profesor;
import com.example.taller2.service.ProfesorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profesores")
public class ProfesorController {
    private final ProfesorService service;
    public ProfesorController(ProfesorService service) { this.service = service; }

    @GetMapping public List<Profesor> listar() { return service.listar(); }
    @GetMapping("/{id}") public Profesor obtener(@PathVariable Long id) { return service.obtener(id); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Profesor crear(@Valid @RequestBody Profesor p) { return service.crear(p); }

    @PutMapping("/{id}")
    public Profesor actualizar(@PathVariable Long id, @Valid @RequestBody Profesor p) { return service.actualizar(id, p); }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}

