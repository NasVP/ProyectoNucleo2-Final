package com.unbosque.siaahora.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unbosque.siaahora.entity.Asignatura;
import com.unbosque.siaahora.service.AsignaturaService;

@RestController
@RequestMapping("/api/asignaturas")
@CrossOrigin(origins = "*")
public class AsignaturaController {

    @Autowired
    private AsignaturaService asignaturaService;

    @GetMapping("/pensum/{pensumId}")
    public ResponseEntity<List<Asignatura>> obtenerPorPensum(
            @PathVariable Long pensumId) {
        return ResponseEntity.ok(
            asignaturaService.obtenerPorPensum(pensumId));
    }

    @GetMapping("/pensum/{pensumId}/semestre/{semestre}")
    public ResponseEntity<List<Asignatura>> obtenerPorPensumYSemestre(
            @PathVariable Long pensumId,
            @PathVariable Integer semestre) {
        return ResponseEntity.ok(
            asignaturaService.obtenerPorPensumYSemestre(pensumId, semestre));
    }

    @PostMapping
    public ResponseEntity<Asignatura> crear(@RequestBody Asignatura asignatura) {
        return ResponseEntity.ok(asignaturaService.crear(asignatura));
    }
}
