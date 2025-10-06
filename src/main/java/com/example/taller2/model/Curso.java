package com.example.taller2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "cursos")
public class Curso {
    // getters/setters/equals/hashCode
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(min = 3, max = 100)
    @Column(nullable = false, unique = true)
    private String nombre;

    @Min(1)
    @Column(nullable = false)
    private int creditos;

    // Muchos cursos pueden tener un mismo profesor responsable
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profesor_id")
    private Profesor profesor;

    // Inversa de la relación en Estudiante (many-to-many)
    @ManyToMany(mappedBy = "cursos")
    private Set<Estudiante> estudiantes = new HashSet<>();

    @Override public boolean equals(Object o) {
        if (this == o) return true; if (!(o instanceof Curso)) return false;
        Curso that = (Curso) o; return Objects.equals(id, that.id);
    }
    @Override public int hashCode() { return Objects.hash(id); }
}
