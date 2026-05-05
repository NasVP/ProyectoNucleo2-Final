package com.unbosque.siaahora.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.service.FranjaHorariaService;

@RestController
@RequestMapping("/api/franjas")
@CrossOrigin(origins = "*")
public class FranjaHorariaController {

    @Autowired
    private FranjaHorariaService franjaService;

    @GetMapping
    public ResponseEntity<List<FranjaHoraria>> obtenerDisponibles() {
        return ResponseEntity.ok(franjaService.obtenerDisponibles());
    }

    @GetMapping("/turno/{turno}")
    public ResponseEntity<List<FranjaHoraria>> obtenerPorTurno(
            @PathVariable String turno) {
        return ResponseEntity.ok(franjaService.obtenerPorTurno(turno));
    }

    @PatchMapping("/{id}/bloquear")
    public ResponseEntity<FranjaHoraria> bloquear(@PathVariable Long id) {
        return ResponseEntity.ok(franjaService.bloquear(id));
    }

    @PatchMapping("/{id}/desbloquear")
    public ResponseEntity<FranjaHoraria> desbloquear(@PathVariable Long id) {
        return ResponseEntity.ok(franjaService.desbloquear(id));
    }

    @PostMapping
public ResponseEntity<FranjaHoraria> crear(@RequestBody FranjaHoraria franja) {
    return ResponseEntity.ok(franjaService.guardar(franja));
}
}
