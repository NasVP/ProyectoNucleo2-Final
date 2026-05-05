package com.unbosque.siaahora.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unbosque.siaahora.entity.Disponibilidad;

@Repository
public interface DisponibilidadRepository 
        extends JpaRepository<Disponibilidad, Long> {

    List<Disponibilidad> findByDocenteId(Long docenteId);

    Optional<Disponibilidad> findByDocenteIdAndDiaSemanaAndFranjaInicio(
        Long docenteId, String diaSemana, String franjaInicio);

    List<Disponibilidad> findByDocenteIdAndEstadoBloqueNot(
        Long docenteId, String estadoBloque);
}