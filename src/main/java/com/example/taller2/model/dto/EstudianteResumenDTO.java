package com.example.taller2.model.dto;

import lombok.Getter;

@Getter
public class EstudianteResumenDTO {
    private Long id;
    private String nombre;
    private String email;
    private int cantidadCursos;

    public EstudianteResumenDTO(Long id, String nombre, String email, Long cant) {
        this.id = id; this.nombre = nombre; this.email = email;
        this.cantidadCursos = cant == null ? 0 : cant.intValue();
    }
}

