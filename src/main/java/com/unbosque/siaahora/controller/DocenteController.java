package com.unbosque.siaahora.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unbosque.siaahora.entity.Disponibilidad;
import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.service.DisponibilidadService;
import com.unbosque.siaahora.service.DocenteService;

@RestController
@RequestMapping("/api/docentes")
@CrossOrigin(origins = "*")
public class DocenteController {

    @Autowired
    private DocenteService docenteService;

    @Autowired
    private DisponibilidadService disponibilidadService;

    @GetMapping
    public ResponseEntity<List<Docente>> obtenerActivos() {
        return ResponseEntity.ok(docenteService.obtenerActivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Docente> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(docenteService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Docente> crear(@RequestBody Docente docente) {
        return ResponseEntity.ok(docenteService.crear(docente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Docente> actualizar(
            @PathVariable Long id,
            @RequestBody Docente docente) {
        return ResponseEntity.ok(docenteService.actualizar(id, docente));
    }

    @PostMapping("/{id}/disponibilidad")
    public ResponseEntity<List<Disponibilidad>> guardarDisponibilidad(
            @PathVariable Long id,
            @RequestBody List<Disponibilidad> disponibilidades) {
        return ResponseEntity.ok(
            disponibilidadService.guardarDisponibilidad(id, disponibilidades));
    }

    @GetMapping("/{id}/disponibilidad")
    public ResponseEntity<List<Disponibilidad>> obtenerDisponibilidad(
            @PathVariable Long id) {
        return ResponseEntity.ok(
            disponibilidadService.obtenerPorDocente(id));
    }
}