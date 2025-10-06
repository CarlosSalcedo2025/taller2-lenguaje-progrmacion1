package com.example.taller2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

import java.util.Objects;

@Getter
@Entity
@Table(name = "profesores")
public class Profesor {
    // getters/setters/equals/hashCode
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(min = 3, max = 80)
    @Column(nullable = false)
    private String nombre;

    @Size(max = 120)
    private String especialidad;

    public void setId(Long id) { this.id = id; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    @Override public boolean equals(Object o) {
        if (this == o) return true; if (!(o instanceof Profesor)) return false;
        Profesor that = (Profesor) o; return Objects.equals(id, that.id);
    }
    @Override public int hashCode() { return Objects.hash(id); }
}

