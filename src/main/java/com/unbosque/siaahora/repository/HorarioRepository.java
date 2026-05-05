package com.unbosque.siaahora.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unbosque.siaahora.entity.Horario;

@Repository
public interface HorarioRepository extends JpaRepository<Horario, Long> {

    Optional<Horario> findBySemestre(String semestre);

    List<Horario> findByEstado(String estado);


    boolean existsBySemestre(String semestre);
}