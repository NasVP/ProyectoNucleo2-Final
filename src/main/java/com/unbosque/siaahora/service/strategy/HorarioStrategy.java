package com.unbosque.siaahora.service.strategy;

import java.util.List;

import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.entity.Horario;
import com.unbosque.siaahora.entity.ParametrizacionGrupo;

public interface HorarioStrategy {
    Horario generar(
        List<ParametrizacionGrupo> parametrizaciones,
        List<Docente> docentes,
        List<FranjaHoraria> franjas
    );
}
