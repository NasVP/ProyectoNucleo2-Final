package com.unbosque.siaahora.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unbosque.siaahora.entity.Asignatura;
import com.unbosque.siaahora.enums.AreaConocimiento;

@Repository
public interface AsignaturaRepository extends JpaRepository<Asignatura, String> {

    List<Asignatura> findByPensumId(Long pensumId);

    List<Asignatura> findByAreaConocimiento(AreaConocimiento area);

    List<Asignatura> findByPensumIdAndSemestreAcademico(
        Long pensumId, Integer semestreAcademico);
}
