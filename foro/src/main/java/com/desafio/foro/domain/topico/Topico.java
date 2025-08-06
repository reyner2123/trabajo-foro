package com.desafio.foro.domain.topico;

import com.desafio.foro.domain.curso.Curso;
import com.desafio.foro.domain.topico.dto.ActualizarTopicoDTO;
import com.desafio.foro.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Table(name = "topicos")
@Entity(name = "Topico")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String mensaje;
    private LocalDateTime fechaCreacion;

    @Enumerated(EnumType.STRING)
    private StatusTopico status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id")
    private Curso curso;

    private Boolean borrado = false;

    public Topico(String titulo, String mensaje, Usuario autor, Curso curso) {
        this.titulo = titulo;
        this.mensaje = mensaje;
        this.fechaCreacion = LocalDateTime.now();
        this.status = StatusTopico.ABIERTO;
        this.autor = autor;
        this.curso = curso;
        this.borrado = false;
    }

    public void actualizarTopico(ActualizarTopicoDTO datosActualizacion) {
        if (datosActualizacion.titulo() != null) {
            this.titulo = datosActualizacion.titulo();
        }
        if (datosActualizacion.mensaje() != null) {
            this.mensaje = datosActualizacion.mensaje();
        }
        if (datosActualizacion.status() != null) {
            this.status = datosActualizacion.status();
        }
    }

    public void eliminar() {
        this.borrado = true;
    }
}