package com.example.taller2.controller;


import com.example.taller2.model.Estudiante;
import com.example.taller2.model.dto.EstudianteResumenDTO;
import com.example.taller2.service.EstudianteService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {
    private final EstudianteService service;
    public EstudianteController(EstudianteService service) { this.service = service; }

    @GetMapping
    public Page<Estudiante> listar(@RequestParam(required = false) String q,
                                   @RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "10") int size,
                                   @RequestParam(defaultValue = "nombre") String sort) {
        return service.listar(q, page, size, sort);
    }

    @GetMapping("/resumen")
    public Page<EstudianteResumenDTO> resumen(@RequestParam(defaultValue = "0") int page,
                                              @RequestParam(defaultValue = "10") int size) {
        return service.listarResumen(page, size);
    }

    @GetMapping("/dominio")
    public Page<Estudiante> porDominio(@RequestParam String d,
                                       @RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "10") int size) {
        return service.buscarPorDominio(d, page, size);
    }

    @GetMapping("/{id}")
    public Estudiante obtener(@PathVariable Long id) { return service.obtener(id); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Estudiante crear(@Valid @RequestBody Estudiante e) { return service.crear(e); }

    @PutMapping("/{id}")
    public Estudiante actualizar(@PathVariable Long id, @Valid @RequestBody Estudiante e) {
        return service.actualizar(id, e);
    }

    @PostMapping("/{id}/inscribir/{cursoId}")
    public Estudiante inscribir(@PathVariable Long id, @PathVariable Long cursoId) {
        return service.inscribirCurso(id, cursoId);
    }

    @DeleteMapping("/{id}/retirar/{cursoId}")
    public Estudiante retirar(@PathVariable Long id, @PathVariable Long cursoId) {
        return service.retirarCurso(id, cursoId);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}

