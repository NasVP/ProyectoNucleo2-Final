package com.unbosque.siaahora.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unbosque.siaahora.entity.Asignatura;
import com.unbosque.siaahora.entity.ParametrizacionGrupo;
import com.unbosque.siaahora.repository.AsignaturaRepository;
import com.unbosque.siaahora.repository.ParametrizacionGrupoRepository;

@Service
public class ParametrizacionService {

    @Autowired
    private ParametrizacionGrupoRepository parametrizacionRepo;


public List<ParametrizacionGrupo> obtenerPorSemestre(String semestre) {
    List<ParametrizacionGrupo> params = parametrizacionRepo.findBySemestre(semestre);
    
    
    params.forEach(p -> {
        if (p.getAsignatura() != null && p.getAsignatura().getPensum() != null) {
            p.getAsignatura().getPensum().getNombre(); 
        }
    });
    return params;
}

    public boolean existeParametrizacion(String semestre) {
        return parametrizacionRepo.existsBySemestre(semestre);
    }

    @Autowired
    private AsignaturaRepository asignaturaRepo;  

    public List<ParametrizacionGrupo> guardar(
            String semestre,
            List<ParametrizacionGrupo> parametrizaciones) {

        for (ParametrizacionGrupo p : parametrizaciones) {

            Asignatura asignatura = asignaturaRepo
                .findById(p.getAsignatura().getCodigo())
                .orElseThrow(() -> new RuntimeException(
                    "Asignatura no encontrada: " + p.getAsignatura().getCodigo()
                ));
            p.setAsignatura(asignatura);  

            int sumaFranjas = p.getGruposManana()
                            + p.getGruposTarde()
                            + p.getGruposNoche();

            if (sumaFranjas != p.getTotalGrupos()) {
                throw new RuntimeException(
                    "La suma de grupos por turno no coincide con el total " +
                    "en la asignatura: " + p.getAsignatura().getCodigo()
                );
            }
            p.setSemestre(semestre);
        }
        return parametrizacionRepo.saveAll(parametrizaciones);
    }
}
