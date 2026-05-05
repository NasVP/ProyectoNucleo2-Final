package com.unbosque.siaahora.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unbosque.siaahora.entity.Horario;
import com.unbosque.siaahora.service.HorarioService;

@RestController
@RequestMapping("/api/horarios")
@CrossOrigin(origins = "*")
public class HorarioController {

    @Autowired
    private HorarioService horarioService;

    @PostMapping("/generar/{semestre}")
    public ResponseEntity<Horario> generar(@PathVariable String semestre) {
        return ResponseEntity.ok(horarioService.generarHorario(semestre));
    }

    @GetMapping("/{semestre}")
    public ResponseEntity<Horario> obtener(@PathVariable String semestre) {
        return ResponseEntity.ok(horarioService.obtenerPorSemestre(semestre));
    }
    @PatchMapping("/{semestre}/publicar")
    public ResponseEntity<Horario> publicar(@PathVariable String semestre) {
        return ResponseEntity.ok(horarioService.publicar(semestre));
    }
}
