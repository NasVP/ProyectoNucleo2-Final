package com.unbosque.siaahora.service.Observer;

import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.entity.Grupo;

public interface RestriccionBlandaObserver {
    int calcularPuntaje(Grupo grupo, FranjaHoraria franja, Docente docente);
    boolean esActiva(String semestre);
}
