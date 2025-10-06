package com.example.taller2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Getter
@Entity
@Table(name = "estudiantes",
        uniqueConstraints = @UniqueConstraint(name = "uk_estudiante_email", columnNames = "email"))
public class Estudiante {
    // getters/setters/equals/hashCode
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(min = 3, max = 80)
    @Column(nullable = false)
    private String nombre;

    @Email @NotBlank
    @Column(nullable = false)
    private String email;

    @Min(16)
    @Column(nullable = false)
    private int edad;

    // Un estudiante puede inscribir muchos cursos; un curso muchos estudiantes
    @ManyToMany
    @JoinTable(name = "estudiantes_cursos",
            joinColumns = @JoinColumn(name = "estudiante_id"),
            inverseJoinColumns = @JoinColumn(name = "curso_id"))
    private Set<Curso> cursos = new HashSet<>();

    public void setId(Long id) { this.id = id; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public void setEmail(String email) { this.email = email; }

    public void setEdad(int edad) { this.edad = edad; }

    public void setCursos(Set<Curso> cursos) { this.cursos = cursos; }

    @Override public boolean equals(Object o) {
        if (this == o) return true; if (!(o instanceof Estudiante)) return false;
        Estudiante that = (Estudiante) o; return Objects.equals(id, that.id);
    }
    @Override public int hashCode() { return Objects.hash(id); }
}
