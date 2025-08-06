package com.desafio.foro.domain.topico.repository;

import com.desafio.foro.domain.topico.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {


    Page<Topico> findAllByBorradoFalse(Pageable pageable);
}