package com.unbosque.siaahora.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unbosque.siaahora.entity.ConflictoHorario;
import com.unbosque.siaahora.enums.MotivoConflicto;

@Repository
public interface ConflictoHorarioRepository 
        extends JpaRepository<ConflictoHorario, Long> {

    List<ConflictoHorario> findBySemestreAndEstado(String semestre, String estado);

    List<ConflictoHorario> findByHorarioId(Long horarioId);

    long countBySemestreAndEstado(String semestre, String estado);

    List<ConflictoHorario> findByMotivo(MotivoConflicto motivo);
}