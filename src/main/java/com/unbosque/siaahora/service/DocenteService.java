package com.unbosque.siaahora.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.enums.AreaConocimiento;
import com.unbosque.siaahora.repository.DocenteRepository;

@Service
public class DocenteService {

    @Autowired
    private DocenteRepository docenteRepo;

    public List<Docente> obtenerActivos() {
        return docenteRepo.findByEstado("ACTIVO");
    }

    public List<Docente> obtenerPorEspecialidad(AreaConocimiento especialidad) {
        return docenteRepo.findByEspecialidad(especialidad);
    }

    public Docente crear(Docente docente) {
        docente.setCargaActualHoras(0);
        docente.setEstado("ACTIVO");
        return docenteRepo.save(docente);
    }

    public Docente obtenerPorId(Long id) {
        return docenteRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Docente no encontrado"));
    }

    public Docente actualizar(Long id, Docente datos) {
        Docente docente = obtenerPorId(id);
        docente.setNombre(datos.getNombre());
        docente.setTipoVinculacion(datos.getTipoVinculacion());
        docente.setCargaMaxHoras(datos.getCargaMaxHoras());
        docente.setEspecialidad(datos.getEspecialidad());
        docente.setEstado(datos.getEstado());
        return docenteRepo.save(docente);
    }
}