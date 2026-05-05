package com.unbosque.siaahora.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unbosque.siaahora.entity.Restriccion;

@Repository
public interface RestriccionRepository extends JpaRepository<Restriccion, Long> {
    List<Restriccion> findByActivaTrue();
    List<Restriccion> findByTipoAndActivaTrue(String tipo);
    List<Restriccion> findBySemestreAndActivaTrue(String semestre);
}
