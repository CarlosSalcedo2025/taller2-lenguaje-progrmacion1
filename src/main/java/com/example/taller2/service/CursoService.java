package com.example.taller2.service;

import com.example.taller2.model.Curso;
import com.example.taller2.model.Profesor;
import com.example.taller2.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {
    private final CursoRepository repo;
    private final ProfesorService profesorService;

    public CursoService(CursoRepository repo, ProfesorService profesorService) {
        this.repo = repo; this.profesorService = profesorService;
    }

    public List<Curso> listar() { return repo.findAll(); }

    public Curso obtener(Long id) {
        Optional<Curso> opt = repo.findById(id);
        if (opt.isPresent()) return opt.get();
        throw new RuntimeException("Curso no encontrado");
    }

    public Curso crear(Curso in, Long profesorId) {
        in.setId(null);
        if (profesorId != null) {
            Profesor p = profesorService.obtener(profesorId);
            in.setProfesor(p);
        } else {
            in.setProfesor(null);
        }
        return repo.save(in);
    }

    public Curso actualizar(Long id, Curso in, Long profesorId) {
        Curso db = obtener(id);
        db.setNombre(in.getNombre());
        db.setCreditos(in.getCreditos());
        if (profesorId != null) {
            Profesor p = profesorService.obtener(profesorId);
            db.setProfesor(p);
        } else {
            db.setProfesor(null);
        }
        return repo.save(db);
    }

    public void eliminar(Long id) { repo.deleteById(id); }
}

