package com.unbosque.siaahora.service.Observer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.entity.Grupo;
import com.unbosque.siaahora.repository.RestriccionRepository;

@Component
public class DisponibilidadDocenteObserver implements RestriccionObserver {

    @Autowired private RestriccionRepository restriccionRepo;

    @Override
    public boolean validar(Grupo grupo, FranjaHoraria franja, Docente docente) {
        if (docente.getDisponibilidades().isEmpty()) return false;

        System.out.println("Docente: " + docente.getNombre() +
    " | Disponibilidades: " + docente.getDisponibilidades().size());

        return docente.getDisponibilidades()
            .stream()
            .anyMatch(d ->
                d.getDiaSemana().equals(franja.getDiaSemana()) &&
                d.getFranjaInicio().equals(franja.getHoraInicio()) &&
                !d.getEstadoBloque().equals("NO_DISPONIBLE")
            );
    }

    @Override
    public boolean esActiva(String semestre) {
        return !restriccionRepo
            .findByTipoAndActivaTrue("DISPONIBILIDAD_DOCENTE")
            .isEmpty();
    }
}
