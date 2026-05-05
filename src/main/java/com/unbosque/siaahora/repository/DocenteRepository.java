package com.unbosque.siaahora.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.enums.AreaConocimiento;

@Repository
public interface DocenteRepository extends JpaRepository<Docente, Long> {
    
    Optional<Docente> findByEmailAndPassword(String email, String password);

    List<Docente> findByEstado(String estado);

    List<Docente> findByEspecialidad(AreaConocimiento especialidad);

    List<Docente> findByEstadoAndEspecialidad(
        String estado, AreaConocimiento especialidad);

    List<Docente> findByEstadoAndCargaActualHorasLessThan(
        String estado, Integer maxHoras);


}
