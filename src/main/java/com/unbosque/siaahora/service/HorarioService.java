package com.unbosque.siaahora.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.entity.Horario;
import com.unbosque.siaahora.entity.ParametrizacionGrupo;

import com.unbosque.siaahora.repository.ConflictoHorarioRepository;
import com.unbosque.siaahora.repository.DocenteRepository;
import com.unbosque.siaahora.repository.FranjaHorariaRepository;
import com.unbosque.siaahora.repository.GrupoRepository;
import com.unbosque.siaahora.repository.HorarioRepository;

import com.unbosque.siaahora.service.strategy.HorarioStrategy;

@Service
public class HorarioService {

    @Autowired
    private HorarioRepository horarioRepo;
    @Autowired
    private GrupoRepository grupoRepo;
    @Autowired
    private DocenteRepository docenteRepo;
    @Autowired
    private FranjaHorariaRepository franjaRepo;
    @Autowired
    private ParametrizacionService parametrizacionService;
    @Autowired
    private ConflictoHorarioRepository conflictoRepo;

    @Qualifier("greedy")
    @Autowired
    private HorarioStrategy estrategia;

    public Horario generarHorario(String semestre) {

        if (!parametrizacionService.existeParametrizacion(semestre)) {
            throw new RuntimeException(
                    "No existe parametrización para el semestre " + semestre +
                            ". Configure los grupos antes de generar.");
        }

        if (horarioRepo.existsBySemestre(semestre)) {
            throw new RuntimeException(
                    "Ya existe un horario generado para el semestre " + semestre);
        }

            List<ParametrizacionGrupo> parametrizaciones =
        parametrizacionService.obtenerPorSemestre(semestre);
    List<Docente> docentes = docenteRepo.findByEstado("ACTIVO");
    List<FranjaHoraria> franjas = franjaRepo.findByBloqueadoFalse();

    Horario horario = estrategia.generar(parametrizaciones, docentes, franjas);
    horario.setSemestre(semestre);

Horario horarioGuardado = horarioRepo.save(horario);

// guarda los grupos exitosos
horario.getGrupos().forEach(g -> {
    g.setHorario(horarioGuardado);
    grupoRepo.save(g);
});

// guarda los conflictos — el cascade se encarga del grupo automáticamente
horario.getConflictos().forEach(c -> {
    c.getGrupo().setHorario(horarioGuardado);
    c.setHorario(horarioGuardado);
    conflictoRepo.save(c);
});

// actualiza carga de docentes
docentes.forEach(d -> docenteRepo.save(d));

return horarioRepo.findById(horarioGuardado.getId()).get();
    }

    public Horario obtenerPorSemestre(String semestre) {
        return horarioRepo.findBySemestre(semestre)
                .orElseThrow(() -> new RuntimeException(
                        "No existe horario para el semestre " + semestre));
    }

    public Horario publicar(String semestre) {
        Horario horario = obtenerPorSemestre(semestre);

        long pendientes = conflictoRepo
                .countBySemestreAndEstado(semestre, "PENDIENTE");

        if (pendientes > 0) {
            throw new RuntimeException(
                    "No se puede publicar el horario. Hay " + pendientes +
                            " conflictos pendientes de resolver.");
        }

        horario.setEstado("PUBLICADO");
        horario.setPublicado(true);
        return horarioRepo.save(horario);
    }
}