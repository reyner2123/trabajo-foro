package com.desafio.foro.domain.usuario.repository;

import com.desafio.foro.domain.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails; // Importante: Asegúrate de importar UserDetails

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Este método es el que el compilador no encuentra.
    // Debe devolver UserDetails porque es lo que espera Spring Security.
    UserDetails findByCorreoElectronico(String correoElectronico);
}
