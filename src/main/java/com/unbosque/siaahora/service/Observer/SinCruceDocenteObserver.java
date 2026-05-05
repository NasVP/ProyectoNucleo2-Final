package com.unbosque.siaahora.service.Observer;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.entity.Grupo;
import com.unbosque.siaahora.repository.RestriccionRepository;

@Component
public class SinCruceDocenteObserver implements RestriccionObserver {

    @Autowired
    private RestriccionRepository restriccionRepo;

    private List<Grupo> gruposEnMemoria = new ArrayList<>();

    public void inicializar(List<Grupo> grupos) {
        this.gruposEnMemoria = grupos;
    }

    @Override
    public boolean validar(Grupo grupo, FranjaHoraria franja, Docente docente) {
        return gruposEnMemoria.stream()
            .noneMatch(g ->
                g.getDocente() != null &&
                g.getDocente().getId().equals(docente.getId()) &&
                g.getFranja() != null &&
                g.getFranja().getId().equals(franja.getId())
            );
    }

    @Override
    public boolean esActiva(String semestre) {
        return !restriccionRepo
            .findByTipoAndActivaTrue("SIN_CRUCE_DOCENTE")
            .isEmpty();
    }
}