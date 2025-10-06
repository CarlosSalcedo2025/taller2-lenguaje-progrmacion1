package com.example.taller2.model.dto;

public record CursoDTO(
        Long id,
        String nombre,
        int creditos,
        Long profesorId,
        String profesorNombre
) {}

