package com.desafio.foro.domain.topico.dto;

import com.desafio.foro.domain.topico.StatusTopico;

/**
 * DTO para la actualización de un tópico existente.
 * Permite actualizar el título, el mensaje y el estado del tópico.
 * Los campos pueden ser nulos, lo que indica que no se actualizarán.
 */
public record ActualizarTopicoDTO(
        String titulo,
        String mensaje,
        StatusTopico status
) {}
