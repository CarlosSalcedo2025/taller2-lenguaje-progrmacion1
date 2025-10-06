package com.example.taller2.service;

import com.example.taller2.model.Profesor;
import com.example.taller2.repository.ProfesorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesorService {
    private final ProfesorRepository repo;
    public ProfesorService(ProfesorRepository repo) { this.repo = repo; }

    public List<Profesor> listar() { return repo.findAll(); }

    public Profesor obtener(Long id) {
        Optional<Profesor> opt = repo.findById(id);
        if (opt.isPresent()) return opt.get();
        throw new RuntimeException("Profesor no encontrado");
    }

    public Profesor crear(Profesor in) { in.setId(null); return repo.save(in); }

    public Profesor actualizar(Long id, Profesor in) {
        Profesor db = obtener(id);
        db.setNombre(in.getNombre());
        db.setEspecialidad(in.getEspecialidad());
        return repo.save(db);
    }

    public void eliminar(Long id) { repo.deleteById(id); }
}

