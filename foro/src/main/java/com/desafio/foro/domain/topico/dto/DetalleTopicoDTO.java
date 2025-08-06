package com.desafio.foro.domain.topico.dto;

import com.desafio.foro.domain.curso.dto.DetalleCursoDTO;
import com.desafio.foro.domain.topico.StatusTopico;
import com.desafio.foro.domain.topico.Topico;
import com.desafio.foro.domain.usuario.dto.DetalleUsuarioDTO;

import java.time.LocalDateTime;


public record DetalleTopicoDTO(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        StatusTopico status,
        DetalleUsuarioDTO autor,
        DetalleCursoDTO curso
) {
    public DetalleTopicoDTO(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus(),
                new DetalleUsuarioDTO(topico.getAutor()),
                new DetalleCursoDTO(topico.getCurso())
        );
    }
}
