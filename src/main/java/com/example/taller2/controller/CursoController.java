package com.example.taller2.controller;

import com.example.taller2.model.Curso;
import com.example.taller2.model.dto.CursoDTO;
import com.example.taller2.repository.CursoRepository;
import com.example.taller2.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {
    private final CursoService service;
    private final CursoRepository cursoRepository;

    public CursoController(CursoService service, CursoRepository cursoRepository) { this.service = service;
        this.cursoRepository = cursoRepository;
    }

    @GetMapping public List<Curso> listar() { return service.listar(); }
    @GetMapping("/{id}") public Curso obtener(@PathVariable Long id) { return service.obtener(id); }

    @GetMapping("/cursos")
    public List<CursoDTO> listarCursos() {
        return cursoRepository.listarDTO();
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Curso crear(@Valid @RequestBody Curso c, @RequestParam(required = false) Long profesorId) {
        return service.crear(c, profesorId);
    }

    @PutMapping("/{id}")
    public Curso actualizar(@PathVariable Long id, @Valid @RequestBody Curso c,
                            @RequestParam(required = false) Long profesorId) {
        return service.actualizar(id, c, profesorId);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}
