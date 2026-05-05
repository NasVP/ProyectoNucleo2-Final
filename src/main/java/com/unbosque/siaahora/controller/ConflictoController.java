package com.unbosque.siaahora.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.unbosque.siaahora.entity.ConflictoHorario;
import com.unbosque.siaahora.entity.Grupo;
import com.unbosque.siaahora.service.ConflictoService;

@RestController
@RequestMapping("/api/conflictos")
@CrossOrigin(origins = "*")
public class ConflictoController {

    @Autowired
    private ConflictoService conflictoService;

    @GetMapping("/pendientes/{semestre}")
    public ResponseEntity<List<ConflictoHorario>> getPendientes(
            @PathVariable String semestre) {
        return ResponseEntity.ok(
            conflictoService.obtenerPendientes(semestre));
    }


    @GetMapping("/pendientes/{semestre}/count")
    public ResponseEntity<Long> contarPendientes(
            @PathVariable String semestre) {
        return ResponseEntity.ok(
            conflictoService.contarPendientes(semestre));
    }


    @PatchMapping("/{conflictoId}/resolver")
    public ResponseEntity<Grupo> resolver(
            @PathVariable Long conflictoId,
            @RequestParam Long docenteId,
            @RequestParam Long franjaId,
            @RequestParam Long adminId) {
        return ResponseEntity.ok(
            conflictoService.resolverManualmente(
                conflictoId, docenteId, franjaId, adminId));
    }
}
