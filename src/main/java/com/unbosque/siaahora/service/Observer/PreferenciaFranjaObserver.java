package com.unbosque.siaahora.service.Observer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.entity.Grupo;
import com.unbosque.siaahora.repository.RestriccionRepository;

@Component
public class PreferenciaFranjaObserver implements RestriccionBlandaObserver {

    @Autowired private RestriccionRepository restriccionRepo;

    @Override
    public int calcularPuntaje(Grupo grupo, FranjaHoraria franja, Docente docente) {
        if (!esActiva(grupo.getSemestre())) return 0;

        // docentes TC tienen preferencia en horario diurno
        if (docente.getTipoVinculacion().equals("TC") &&
            franja.getTurno().equals("MANANA")) {
            return 5;
        }
        return 0;
    }

    @Override
    public boolean esActiva(String semestre) {
        return !restriccionRepo
            .findByTipoAndActivaTrue("PREFERENCIA_FRANJA")
            .isEmpty();
    }
}
