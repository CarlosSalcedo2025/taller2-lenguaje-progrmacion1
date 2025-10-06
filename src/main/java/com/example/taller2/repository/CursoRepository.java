package com.example.taller2.repository;

import com.example.taller2.model.Curso;
import com.example.taller2.model.dto.CursoDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    Optional<Curso> findByNombre(String nombre);


    @Query("""
    select new com.example.taller2.model.dto.CursoDTO(
      c.id, c.nombre, c.creditos,
      p.id, p.nombre
    )
    from Curso c
    left join c.profesor p
  """)
    List<CursoDTO> listarDTO();

}

