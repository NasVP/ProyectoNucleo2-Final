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

import com.unbosque.siaahora.entity.Restriccion;
import com.unbosque.siaahora.service.RestriccionService;

@RestController
@RequestMapping("/api/restricciones")
@CrossOrigin(origins = "*")
public class RestriccionController {

    @Autowired
    private RestriccionService restriccionService;

    @GetMapping
    public ResponseEntity<List<Restriccion>> obtenerActivas() {
        return ResponseEntity.ok(restriccionService.obtenerActivas());
    }

    @PostMapping
    public ResponseEntity<Restriccion> crear(
            @RequestBody Restriccion restriccion) {
        return ResponseEntity.ok(restriccionService.crear(restriccion));
    }

    @PatchMapping("/{id}/activar")
    public ResponseEntity<Restriccion> activar(@PathVariable Long id) {
        return ResponseEntity.ok(restriccionService.activar(id));
    }

    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Restriccion> desactivar(@PathVariable Long id) {
        return ResponseEntity.ok(restriccionService.desactivar(id));
    }
}
