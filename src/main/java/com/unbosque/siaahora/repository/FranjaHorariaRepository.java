package com.unbosque.siaahora.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unbosque.siaahora.entity.FranjaHoraria;

@Repository
public interface FranjaHorariaRepository 
        extends JpaRepository<FranjaHoraria, Long> {

    List<FranjaHoraria> findByBloqueadoFalse();

    List<FranjaHoraria> findByDiaSemana(String diaSemana);

    List<FranjaHoraria> findByTurnoAndBloqueadoFalse(String turno);
}