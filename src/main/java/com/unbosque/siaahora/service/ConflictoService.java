package com.unbosque.siaahora.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unbosque.siaahora.entity.AdministrativoAcademico;
import com.unbosque.siaahora.entity.ConflictoHorario;
import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.entity.Grupo;
import com.unbosque.siaahora.repository.AdministrativoAcademicoRepository;
import com.unbosque.siaahora.repository.ConflictoHorarioRepository;
import com.unbosque.siaahora.repository.DocenteRepository;
import com.unbosque.siaahora.repository.FranjaHorariaRepository;
import com.unbosque.siaahora.repository.GrupoRepository;

@Service
public class ConflictoService {

    @Autowired private ConflictoHorarioRepository conflictoRepo;
    @Autowired private GrupoRepository grupoRepo;
    @Autowired private DocenteRepository docenteRepo;
    @Autowired private FranjaHorariaRepository franjaRepo;
    @Autowired private AdministrativoAcademicoRepository adminRepo;

    public List<ConflictoHorario> obtenerPendientes(String semestre) {
        return conflictoRepo.findBySemestreAndEstado(semestre, "PENDIENTE");
    }

    public long contarPendientes(String semestre) {
        return conflictoRepo.countBySemestreAndEstado(semestre, "PENDIENTE");
    }

    public Grupo resolverManualmente(Long conflictoId,
                                     Long docenteId,
                                     Long franjaId,
                                     Long adminId) {

        ConflictoHorario conflicto = conflictoRepo.findById(conflictoId)
            .orElseThrow(() -> new RuntimeException("Conflicto no encontrado"));

        Docente docente = docenteRepo.findById(docenteId)
            .orElseThrow(() -> new RuntimeException("Docente no encontrado"));

        FranjaHoraria franja = franjaRepo.findById(franjaId)
            .orElseThrow(() -> new RuntimeException("Franja no encontrada"));

        AdministrativoAcademico admin = adminRepo.findById(adminId)
            .orElseThrow(() -> new RuntimeException("Administrador no encontrado"));

        Grupo grupo = conflicto.getGrupo();


        boolean fueraEspecialidad = docente.getEspecialidad() == null ||
            !docente.getEspecialidad().equals(
                grupo.getAsignatura().getAreaConocimiento());

        grupo.setDocente(docente);
        grupo.setFranja(franja);
        grupo.setEstado("ACTIVO");
        grupo.setAsignacionManual(true);
        grupo.setAsignacionFueraEspecialidad(fueraEspecialidad);

        docente.setCargaActualHoras(
            docente.getCargaActualHoras() +
            grupo.getAsignatura().getHorasSemanales()
        );
        docenteRepo.save(docente);
    
        conflicto.setEstado("RESUELTO");
        conflicto.setFechaResolucion(LocalDateTime.now());
        conflicto.setResueltoPor(admin);
        conflictoRepo.save(conflicto);

        return grupoRepo.save(grupo);
    }
}
