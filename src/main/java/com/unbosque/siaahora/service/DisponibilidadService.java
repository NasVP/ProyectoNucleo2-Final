package com.unbosque.siaahora.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unbosque.siaahora.entity.Disponibilidad;
import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.repository.DisponibilidadRepository;
import com.unbosque.siaahora.repository.DocenteRepository;

@Service
public class DisponibilidadService {

    @Autowired
    private DisponibilidadRepository disponibilidadRepo;

    @Autowired
    private DocenteRepository docenteRepo;

    public List<Disponibilidad> obtenerPorDocente(Long docenteId) {
        return disponibilidadRepo.findByDocenteId(docenteId);
    }

    public List<Disponibilidad> guardarDisponibilidad(
            Long docenteId, List<Disponibilidad> disponibilidades) {

        Docente docente = docenteRepo.findById(docenteId)
            .orElseThrow(() -> new RuntimeException("Docente no encontrado"));

        List<Disponibilidad> anterior = disponibilidadRepo
            .findByDocenteId(docenteId);
        disponibilidadRepo.deleteAll(anterior);

        disponibilidades.forEach(d -> d.setDocente(docente));
        return disponibilidadRepo.saveAll(disponibilidades);
    }
}
