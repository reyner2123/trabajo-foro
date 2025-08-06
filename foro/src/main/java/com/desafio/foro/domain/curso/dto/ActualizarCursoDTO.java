package com.desafio.foro.domain.curso.dto;


import com.desafio.foro.domain.curso.Categoria;

public record ActualizarCursoDTO(
        String nombre,
        Categoria categoria
) {
}
