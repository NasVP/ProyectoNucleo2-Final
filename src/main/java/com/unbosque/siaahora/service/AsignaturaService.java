package com.unbosque.siaahora.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unbosque.siaahora.entity.Asignatura;
import com.unbosque.siaahora.repository.AsignaturaRepository;

@Service
public class AsignaturaService {

    @Autowired
    private AsignaturaRepository asignaturaRepo;

    public List<Asignatura> obtenerPorPensum(Long pensumId) {
        return asignaturaRepo.findByPensumId(pensumId);
    }

    public List<Asignatura> obtenerPorPensumYSemestre(
            Long pensumId, Integer semestreAcademico) {
        return asignaturaRepo.findByPensumIdAndSemestreAcademico(
            pensumId, semestreAcademico);
    }

    public Asignatura crear(Asignatura asignatura) {
        return asignaturaRepo.save(asignatura);
    }

    public Asignatura obtenerPorCodigo(String codigo) {
        return asignaturaRepo.findById(codigo)
            .orElseThrow(() -> new RuntimeException("Asignatura no encontrada"));
    }
}