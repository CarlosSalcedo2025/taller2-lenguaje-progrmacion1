package com.example.taller2.repository;

import com.example.taller2.model.Estudiante;

import com.example.taller2.model.dto.EstudianteResumenDTO;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    boolean existsByEmail(String email);

    // Paginación + filtro simple (por nombre que contenga)
    Page<Estudiante> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);

    // Proyección con JPQL para resumen
    @Query("""
    SELECT new com.example.taller2.model.dto.EstudianteResumenDTO(
      e.id, e.nombre, e.email, COUNT(c))
    FROM Estudiante e
    LEFT JOIN e.cursos c
    GROUP BY e.id, e.nombre, e.email
  """)
    Page<EstudianteResumenDTO> listarResumen(Pageable pageable);

    // Consulta nativa de ejemplo: correo por dominio
    @Query(value = "SELECT * FROM estudiantes WHERE email LIKE CONCAT('%', :dominio)",
            nativeQuery = true)
    Page<Estudiante> buscarPorDominioEmail(@Param("dominio") String dominio, Pageable pageable);
}

