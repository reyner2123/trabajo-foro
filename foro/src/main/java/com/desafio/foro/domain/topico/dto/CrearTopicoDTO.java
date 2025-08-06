package com.desafio.foro.domain.topico.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO para la creación de un nuevo tópico.
 * Contiene los datos necesarios para registrar un nuevo tópico en el sistema.
 */
public record CrearTopicoDTO(
        @NotBlank
        String titulo,
        @NotBlank
        String mensaje,
        @NotNull
        Long autorId, // Se usa el ID del usuario para la relación
        @NotNull
        Long cursoId // Se usa el ID del curso para la relación
) {}
