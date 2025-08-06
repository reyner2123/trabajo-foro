package com.desafio.foro.domain.curso.dto;

import com.desafio.foro.domain.curso.Categoria;
import com.desafio.foro.domain.curso.Curso;

public record DetalleCursoDTO(
        Long id,
        String nombre,
        Categoria categoria
) {
        public DetalleCursoDTO(Curso curso) {
                this(curso.getId(),
                        curso.getNombre(),
                        curso.getCategoria());
        }
}
