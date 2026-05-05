package com.unbosque.siaahora.service.strategy;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unbosque.siaahora.entity.ConflictoHorario;
import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.entity.Grupo;
import com.unbosque.siaahora.entity.Horario;
import com.unbosque.siaahora.entity.ParametrizacionGrupo;
import com.unbosque.siaahora.enums.MotivoConflicto;
import com.unbosque.siaahora.service.ResultadoAsignacion;
import com.unbosque.siaahora.service.ValidadorRestricciones;

@Component("greedy")
public class GreedyBacktrackingStrategy implements HorarioStrategy {

    @Autowired
    private ValidadorRestricciones validador;

    public Horario generar(List<ParametrizacionGrupo> parametrizaciones,
            List<Docente> docentes,
            List<FranjaHoraria> franjas) {

        Horario horario = new Horario();
        horario.setFechaGeneracion(LocalDate.now());
        horario.setEstado("BORRADOR");
        horario.setPublicado(false);
        validador.inicializar(horario.getGrupos());

        parametrizaciones.sort(Comparator.comparingInt(
                p -> p.getAsignatura().getHorasSemanales()));
        Collections.reverse(parametrizaciones);

        for (ParametrizacionGrupo param : parametrizaciones) {

            List<Grupo> gruposAGenerar = crearGrupos(param);

            for (Grupo grupo : gruposAGenerar) {
                if (horario.getGrupos().stream()
            .anyMatch(g -> g.getCodigo().equals(grupo.getCodigo()))) {
            continue;
            }

                List<FranjaHoraria> franjasFiltradas = franjas.stream()
                        .filter(f -> f.getTurno().equals(grupo.getTurno()))
                        .collect(Collectors.toList());

                ResultadoAsignacion resultado = intentarAsignar(
                        grupo, docentes, franjasFiltradas);

                if (resultado.isExitoso()) {
                    grupo.setDocente(resultado.getDocente());
                    grupo.setFranja(resultado.getFranja());
                    grupo.setEstado("ACTIVO");
                    grupo.setAsignacionManual(false);
                    grupo.setAsignacionFueraEspecialidad(resultado.isFueraEspecialidad());

                    resultado.getDocente().setCargaActualHoras(
                            resultado.getDocente().getCargaActualHoras() +
                                    grupo.getAsignatura().getHorasSemanales());

                    horario.agregarGrupo(grupo);

                } else {
                    grupo.setEstado("PENDIENTE_ASIGNACION");

                    ConflictoHorario conflicto = new ConflictoHorario();
                    conflicto.setGrupo(grupo);
                    conflicto.setMotivo(resultado.getMotivo());
                    conflicto.setDescripcion(resultado.getDescripcion());
                    conflicto.setEstado("PENDIENTE");
                    conflicto.setFechaDeteccion(LocalDateTime.now());
                    conflicto.setSemestre(param.getSemestre());

                    horario.agregarConflicto(conflicto);
                }
            }
        }
        return horario;
    }


    private List<Grupo> crearGrupos(ParametrizacionGrupo param) {
        List<Grupo> grupos = new ArrayList<>();
        int contador = 1;

        for (int i = 0; i < param.getGruposManana(); i++) {
            grupos.add(construirGrupo(param, contador++, "MANANA"));
        }
        for (int i = 0; i < param.getGruposTarde(); i++) {
            grupos.add(construirGrupo(param, contador++, "TARDE"));
        }
        for (int i = 0; i < param.getGruposNoche(); i++) {
            grupos.add(construirGrupo(param, contador++, "NOCHE"));
        }
        return grupos;
    }

    private Grupo construirGrupo(ParametrizacionGrupo param,
            int numero, String turno) {
        Grupo grupo = new Grupo();
        grupo.setCodigo(param.getAsignatura().getCodigo() +
                "-0" + numero);
        grupo.setSemestre(param.getSemestre());
        grupo.setAsignatura(param.getAsignatura());
        grupo.setPensum(param.getAsignatura().getPensum());
        grupo.setTurno(turno);
        grupo.setCupoMaximo(40);
        grupo.setEstudiantesMatriculados(0);
        grupo.setEstado("PENDIENTE_ASIGNACION");
        grupo.setAsignacionManual(false);
        grupo.setAsignacionFueraEspecialidad(false);
        return grupo;
    }

private ResultadoAsignacion intentarAsignar(Grupo grupo,
        List<Docente> docentes,
        List<FranjaHoraria> franjas) {

    List<Docente> docentesEspecialidad = docentes.stream()
            .filter(d -> d.getEstado().equals("ACTIVO") &&
                    d.getEspecialidad() != null &&
                    d.getEspecialidad().equals(
                            grupo.getAsignatura().getAreaConocimiento()))
            .collect(Collectors.toList());

    System.out.println("  Docentes con especialidad: " + docentesEspecialidad.size());

    ResultadoAsignacion resultado = buscarMejorAsignacion(
            grupo, docentesEspecialidad, franjas, false);

    System.out.println("  Resultado con especialidad: " + resultado.isExitoso());

    if (resultado.isExitoso()) return resultado;

    List<Docente> todosActivos = docentes.stream()
            .filter(d -> d.getEstado().equals("ACTIVO"))
            .collect(Collectors.toList());

    System.out.println("  Intentando con todos (" + todosActivos.size() + " docentes)");

    resultado = buscarMejorAsignacion(grupo, todosActivos, franjas, true);

    System.out.println("  Resultado con todos: " + resultado.isExitoso());

    if (resultado.isExitoso()) return resultado;

    ResultadoAsignacion motivo = diagnosticarMotivo(grupo, todosActivos, franjas);
    System.out.println("  CONFLICTO - motivo: " + motivo.getMotivo());
    return motivo;
}

    private ResultadoAsignacion buscarMejorAsignacion(Grupo grupo,
            List<Docente> docentes,
            List<FranjaHoraria> franjas,
            boolean fueraEspecialidad) {
        Docente mejorDocente = null;
        FranjaHoraria mejorFranja = null;
        int mejorPuntaje = -1;

for (FranjaHoraria franja : franjas) {
    for (Docente docente : docentes) {

        if (!validador.validarDuras(grupo, franja, docente)) {
            System.out.println("Rechazado: " + docente.getNombre() + " para " + franja.getId());
            continue;
        }
        int puntaje = validador.calcularPuntajeBlandas(grupo, franja, docente);

        if (puntaje > mejorPuntaje) {
            mejorPuntaje = puntaje;
            mejorDocente = docente;
            mejorFranja = franja;
        }
    }
}

        if (mejorDocente != null) {
            ResultadoAsignacion r = ResultadoAsignacion.exito(
                    mejorDocente, mejorFranja);
            r.setFueraEspecialidad(fueraEspecialidad);
            return r;
        }
        return ResultadoAsignacion.sinResultado();
    }

    private ResultadoAsignacion diagnosticarMotivo(Grupo grupo,
            List<Docente> docentes,
            List<FranjaHoraria> franjas) {
        if (docentes.isEmpty()) {
            return ResultadoAsignacion.fallo(
                    MotivoConflicto.SIN_DOCENTE_REGISTRADO,
                    "No hay docentes activos para " +
                            grupo.getAsignatura().getNombre());
        }

        boolean hayFranjas = !franjas.isEmpty();
        if (!hayFranjas) {
            return ResultadoAsignacion.fallo(
                    MotivoConflicto.SIN_FRANJA_DISPONIBLE,
                    "No hay franjas de " + grupo.getTurno() +
                            " disponibles para " + grupo.getAsignatura().getNombre());
        }

        boolean hayDisponibilidad = docentes.stream()
                .anyMatch(d -> !d.getDisponibilidades().isEmpty());
        if (!hayDisponibilidad) {
            return ResultadoAsignacion.fallo(
                    MotivoConflicto.SIN_DISPONIBILIDAD,
                    "Ningún docente ha registrado disponibilidad");
        }

        return ResultadoAsignacion.fallo(
                MotivoConflicto.CARGA_MAXIMA_ALCANZADA,
                "Todos los docentes disponibles han alcanzado su carga máxima");
    }
}
