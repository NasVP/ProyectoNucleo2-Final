package com.unbosque.siaahora.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unbosque.siaahora.entity.Pensum;
import com.unbosque.siaahora.repository.PensumRepository;

@Service
public class PensumService {

    @Autowired
    private PensumRepository pensumRepo;

    public List<Pensum> obtenerTodos() {
        return pensumRepo.findAll();
    }

    public List<Pensum> obtenerActivos() {
        return pensumRepo.findByActivoTrue();
    }

    public Pensum crear(Pensum pensum) {
        return pensumRepo.save(pensum);
    }

    public Pensum obtenerPorId(Long id) {
        return pensumRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Pensum no encontrado"));
    }
}
