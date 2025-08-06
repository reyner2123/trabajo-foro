package com.desafio.foro.domain.usuario.dto;


import com.desafio.foro.domain.usuario.Usuario;

public record DetalleUsuarioDTO(Long id, String nombre, String correoElectronico) {
    public DetalleUsuarioDTO(Usuario usuario) {
        // Corregido: Usar getUsername() que devuelve el correo electrónico
        this(usuario.getId(), usuario.getNombre(), usuario.getUsername());
    }
}