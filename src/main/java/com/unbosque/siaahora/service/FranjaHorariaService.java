package com.unbosque.siaahora.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.repository.FranjaHorariaRepository;

@Service
public class FranjaHorariaService {

    @Autowired
    private FranjaHorariaRepository franjaRepo;

    public List<FranjaHoraria> obtenerDisponibles() {
        return franjaRepo.findByBloqueadoFalse();
    }

    public List<FranjaHoraria> obtenerPorTurno(String turno) {
        return franjaRepo.findByTurnoAndBloqueadoFalse(turno);
    }

    public FranjaHoraria bloquear(Long id) {
        FranjaHoraria franja = franjaRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Franja no encontrada"));
        franja.setBloqueado(true);
        return franjaRepo.save(franja);
    }

    public FranjaHoraria desbloquear(Long id) {
        FranjaHoraria franja = franjaRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Franja no encontrada"));
        franja.setBloqueado(false);
        return franjaRepo.save(franja);
    }

    public FranjaHoraria guardar(FranjaHoraria franja) {
    return franjaRepo.save(franja);
}
}
