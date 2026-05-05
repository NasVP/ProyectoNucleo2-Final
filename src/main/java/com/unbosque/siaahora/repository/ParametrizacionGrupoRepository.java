package com.unbosque.siaahora.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unbosque.siaahora.entity.ParametrizacionGrupo;

@Repository
public interface ParametrizacionGrupoRepository 
        extends JpaRepository<ParametrizacionGrupo, Long> {

    List<ParametrizacionGrupo> findBySemestre(String semestre);

    Optional<ParametrizacionGrupo> findBySemestreAndAsignaturaCodigo(
        String semestre, String asignaturaCodigo);

    boolean existsBySemestre(String semestre);
}