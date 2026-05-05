package com.unbosque.siaahora.service.Observer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.entity.Grupo;
import com.unbosque.siaahora.repository.RestriccionRepository;

@Component
public class EspecialidadDocenteObserver implements RestriccionBlandaObserver {

    @Autowired private RestriccionRepository restriccionRepo;

    @Override
    public int calcularPuntaje(Grupo grupo, FranjaHoraria franja, Docente docente) {
        if (!esActiva(grupo.getSemestre())) return 0;

        if (docente.getEspecialidad() == null) return 0;

        if (docente.getEspecialidad().equals(
                grupo.getAsignatura().getAreaConocimiento())) {
            return 10;  // coincide especialidad
        }
        return 0;
    }

    @Override
    public boolean esActiva(String semestre) {
        return !restriccionRepo
            .findByTipoAndActivaTrue("ESPECIALIDAD_DOCENTE")
            .isEmpty();
    }
}