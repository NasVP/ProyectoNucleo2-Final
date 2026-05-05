package com.unbosque.siaahora.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unbosque.siaahora.entity.Restriccion;
import com.unbosque.siaahora.repository.RestriccionRepository;

@Service
public class RestriccionService {

    @Autowired
    private RestriccionRepository restriccionRepo;

    public List<Restriccion> obtenerActivas() {
        return restriccionRepo.findByActivaTrue();
    }

    public Restriccion crear(Restriccion restriccion) {
        restriccion.setActiva(true);
        return restriccionRepo.save(restriccion);
    }

    public Restriccion activar(Long id) {
        Restriccion r = restriccionRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Restricción no encontrada"));
        r.setActiva(true);
        return restriccionRepo.save(r);
    }

    public Restriccion desactivar(Long id) {
        Restriccion r = restriccionRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Restricción no encontrada"));
        r.setActiva(false);
        return restriccionRepo.save(r);
    }
}