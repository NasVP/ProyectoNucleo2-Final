package com.unbosque.siaahora.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unbosque.siaahora.entity.Grupo;

@Repository
public interface GrupoRepository extends JpaRepository<Grupo, Long> {

    List<Grupo> findBySemestre(String semestre);

    List<Grupo> findBySemestreAndEstado(String semestre, String estado);

    List<Grupo> findBySemestreAndEstudiantesMatriculadosLessThan(
        String semestre, Integer minEstudiantes);

    List<Grupo> findBySemestreAndDocenteIsNull(String semestre);

    List<Grupo> findBySemestreAndDocenteId(String semestre, Long docenteId);

    List<Grupo> findBySemestreAndAsignaturaCodigo(
        String semestre, String asignaturaCodigo);
}
