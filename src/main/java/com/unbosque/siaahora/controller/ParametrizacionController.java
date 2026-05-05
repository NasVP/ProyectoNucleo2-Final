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

import com.unbosque.siaahora.entity.ParametrizacionGrupo;
import com.unbosque.siaahora.service.ParametrizacionService;

@RestController
@RequestMapping("/api/parametrizacion")
@CrossOrigin(origins = "*")
public class ParametrizacionController {

    @Autowired
    private ParametrizacionService parametrizacionService;

    @GetMapping("/{semestre}")
    public ResponseEntity<List<ParametrizacionGrupo>> obtenerPorSemestre(
            @PathVariable String semestre) {
        return ResponseEntity.ok(
            parametrizacionService.obtenerPorSemestre(semestre));
    }

    @GetMapping("/{semestre}/existe")
    public ResponseEntity<Boolean> existeParametrizacion(
            @PathVariable String semestre) {
        return ResponseEntity.ok(
            parametrizacionService.existeParametrizacion(semestre));
    }

    @PostMapping("/{semestre}")
    public ResponseEntity<List<ParametrizacionGrupo>> guardar(
            @PathVariable String semestre,
            @RequestBody List<ParametrizacionGrupo> parametrizaciones) {
        return ResponseEntity.ok(
            parametrizacionService.guardar(semestre, parametrizaciones));
    }
}
