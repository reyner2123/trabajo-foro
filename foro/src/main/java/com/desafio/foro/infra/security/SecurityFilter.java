package com.desafio.foro.infra.security;

import com.desafio.foro.domain.usuario.repository.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // Obtener el token del header de la solicitud
        var authHeader = request.getHeader("Authorization");

        // Verificar si el token existe
        if (authHeader != null) {
            // Extraer el token, eliminando la palabra "Bearer "
            var token = authHeader.replace("Bearer ", "");
            // Validar el token y obtener el sujeto (correo electrónico)
            var nombreUsuario = tokenService.getSubject(token);
            if (nombreUsuario != null) {
                // El token es válido, ahora buscamos el usuario en la base de datos
                var usuario = usuarioRepository.findByCorreoElectronico(nombreUsuario);

                // Crear un objeto de autenticación para Spring Security
                var authentication = new UsernamePasswordAuthenticationToken(
                        usuario,
                        null,
                        usuario.getAuthorities()
                );

                // Forzar el inicio de sesión para el usuario
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }

        // Continuar con el siguiente filtro en la cadena
        filterChain.doFilter(request, response);
    }
}
