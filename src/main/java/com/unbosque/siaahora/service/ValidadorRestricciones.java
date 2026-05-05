package com.unbosque.siaahora.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.entity.Grupo;
import com.unbosque.siaahora.service.Observer.RestriccionBlandaObserver;
import com.unbosque.siaahora.service.Observer.RestriccionObserver;
import com.unbosque.siaahora.service.Observer.SinCruceDocenteObserver;

@Service
public class ValidadorRestricciones {

    @Autowired
    private List<RestriccionObserver> observersDuros;

    @Autowired
    private List<RestriccionBlandaObserver> observersBlandos;

    @Autowired
    private SinCruceDocenteObserver sinCruceObserver;

    public void inicializar(List<Grupo> gruposEnMemoria) {
        sinCruceObserver.inicializar(gruposEnMemoria);
    }

    public boolean validarDuras(Grupo grupo, FranjaHoraria franja,
                                 Docente docente) {
        return observersDuros.stream()
            .filter(obs -> obs.esActiva(grupo.getSemestre()))
            .allMatch(obs -> obs.validar(grupo, franja, docente));
    }

    public int calcularPuntajeBlandas(Grupo grupo, FranjaHoraria franja,
                                       Docente docente) {
        return observersBlandos.stream()
            .filter(obs -> obs.esActiva(grupo.getSemestre()))
            .mapToInt(obs -> obs.calcularPuntaje(grupo, franja, docente))
            .sum();
    }
}