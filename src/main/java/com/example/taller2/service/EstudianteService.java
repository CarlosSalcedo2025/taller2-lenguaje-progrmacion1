package com.example.taller2.service;


import com.example.taller2.model.Curso;
import com.example.taller2.model.Estudiante;
import com.example.taller2.model.dto.EstudianteResumenDTO;
import com.example.taller2.repository.CursoRepository;
import com.example.taller2.repository.EstudianteRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EstudianteService {
    private final EstudianteRepository repo;
    private final CursoRepository cursoRepo;

    public EstudianteService(EstudianteRepository repo, CursoRepository cursoRepo) {
        this.repo = repo; this.cursoRepo = cursoRepo;
    }

    public Page<Estudiante> listar(String q, int page, int size, String sort) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sort).ascending());
        if (q != null && !q.isBlank()) {
            return repo.findByNombreContainingIgnoreCase(q, pageable);
        }
        return repo.findAll(pageable);
    }

    public Page<EstudianteResumenDTO> listarResumen(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("nombre").ascending());
        return repo.listarResumen(pageable);
    }

    public Page<Estudiante> buscarPorDominio(String dominio, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repo.buscarPorDominioEmail(dominio, pageable);
    }

    public Estudiante obtener(Long id) {
        Optional<Estudiante> opt = repo.findById(id);
        if (opt.isPresent()) return opt.get();
        throw new RuntimeException("Estudiante no encontrado");
    }

    public Estudiante crear(Estudiante in) {
        if (repo.existsByEmail(in.getEmail())) {
            throw new RuntimeException("Email ya registrado");
        }
        in.setId(null);
        return repo.save(in);
    }

    public Estudiante actualizar(Long id, Estudiante in) {
        Estudiante db = obtener(id);
        if (!db.getEmail().equalsIgnoreCase(in.getEmail()) && repo.existsByEmail(in.getEmail())) {
            throw new RuntimeException("Email ya registrado");
        }
        db.setNombre(in.getNombre());
        db.setEmail(in.getEmail());
        db.setEdad(in.getEdad());
        return repo.save(db);
    }

    public Estudiante inscribirCurso(Long estudianteId, Long cursoId) {
        Estudiante e = obtener(estudianteId);
        Curso c = cursoRepo.findById(cursoId).orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        e.getCursos().add(c);
        return repo.save(e);
    }

    public Estudiante retirarCurso(Long estudianteId, Long cursoId) {
        Estudiante e = obtener(estudianteId);
        Curso c = cursoRepo.findById(cursoId).orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        e.getCursos().remove(c);
        return repo.save(e);
    }

    public void eliminar(Long id) { repo.deleteById(id); }
}

