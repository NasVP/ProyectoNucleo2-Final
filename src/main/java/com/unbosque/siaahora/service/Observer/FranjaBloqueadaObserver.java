package com.unbosque.siaahora.service.Observer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.entity.Grupo;
import com.unbosque.siaahora.entity.Restriccion;
import com.unbosque.siaahora.repository.RestriccionRepository;

@Component
public class FranjaBloqueadaObserver implements RestriccionObserver {

    @Autowired private RestriccionRepository restriccionRepo;

    @Override
    public boolean validar(Grupo grupo, FranjaHoraria franja, Docente docente) {
        if (franja.getBloqueado()) return false;

        // verifica también contra restricciones configuradas en BD
        List<Restriccion> franjasBlockeadas = restriccionRepo
            .findByTipoAndActivaTrue("FRANJA_BLOQUEADA");

        return franjasBlockeadas.stream()
            .noneMatch(r ->
                franja.getHoraInicio().equals(
                    r.getValorParametro().split("-")[0])
            );
    }

    @Override
    public boolean esActiva(String semestre) {
        return true;
    }
}