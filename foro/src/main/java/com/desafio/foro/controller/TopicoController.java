package com.desafio.foro.controller;

import com.desafio.foro.domain.topico.Topico;
import com.desafio.foro.domain.topico.dto.ActualizarTopicoDTO;
import com.desafio.foro.domain.topico.dto.CrearTopicoDTO;
import com.desafio.foro.domain.topico.dto.DetalleTopicoDTO;
import com.desafio.foro.domain.topico.repository.TopicoRepository;
import com.desafio.foro.domain.usuario.Usuario;
import com.desafio.foro.domain.usuario.repository.UsuarioRepository;
import com.desafio.foro.domain.curso.Curso;
import com.desafio.foro.domain.curso.repository.CursoRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
@SecurityRequirement(name = "bearer-key")
@Tag(name = "Tópico", description = "CRUD para la gestión de tópicos en el foro")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private CursoRepository cursoRepository;

    @PostMapping
    @Transactional
    @Operation(summary = "Crea un nuevo tópico en la base de datos")
    public ResponseEntity<DetalleTopicoDTO> crearTopico(@RequestBody @Valid CrearTopicoDTO crearTopicoDTO, UriComponentsBuilder uriBuilder) {
        Usuario autor = usuarioRepository.getReferenceById(crearTopicoDTO.autorId());
        Curso curso = cursoRepository.getReferenceById(crearTopicoDTO.cursoId());

        Topico topico = new Topico(crearTopicoDTO.titulo(), crearTopicoDTO.mensaje(), autor, curso);
        topicoRepository.save(topico);

        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new DetalleTopicoDTO(topico));
    }

    @GetMapping
    @Operation(summary = "Muestra todos los tópicos activos del foro")
    public ResponseEntity<Page<DetalleTopicoDTO>> listarTopicos(@PageableDefault(size = 10, sort = {"fechaCreacion"}) Pageable pageable) {
        Page<DetalleTopicoDTO> pagina = topicoRepository.findAllByBorradoFalse(pageable)
                .map(DetalleTopicoDTO::new);
        return ResponseEntity.ok(pagina);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Muestra un tópico específico por su ID")
    public ResponseEntity<DetalleTopicoDTO> mostrarTopico(@PathVariable Long id) {
        Topico topico = topicoRepository.getReferenceById(id);
        var datosTopico = new DetalleTopicoDTO(topico);
        return ResponseEntity.ok(datosTopico);
    }

    @PutMapping("/{id}")
    @Transactional
    @Operation(summary = "Actualiza el título, mensaje y/o estado de un tópico")
    public ResponseEntity<DetalleTopicoDTO> actualizarTopico(@PathVariable Long id, @RequestBody @Valid ActualizarTopicoDTO actualizarTopicoDTO) {
        Topico topico = topicoRepository.getReferenceById(id);
        topico.actualizarTopico(actualizarTopicoDTO);
        return ResponseEntity.ok(new DetalleTopicoDTO(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    @Operation(summary = "Elimina lógicamente un tópico de la base de datos")
    public ResponseEntity eliminarTopico(@PathVariable Long id) {
        Topico topico = topicoRepository.getReferenceById(id);
        topico.eliminar();
        return ResponseEntity.noContent().build();
    }
}