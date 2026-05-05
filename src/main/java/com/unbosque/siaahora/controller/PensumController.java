package com.unbosque.siaahora.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unbosque.siaahora.entity.Pensum;
import com.unbosque.siaahora.service.PensumService;

@RestController
@RequestMapping("/api/pensums")
@CrossOrigin(origins = "*")
public class PensumController {

    @Autowired
    private PensumService pensumService;

    @GetMapping
    public ResponseEntity<List<Pensum>> obtenerTodos() {
        return ResponseEntity.ok(pensumService.obtenerTodos());
    }

    @GetMapping("/activos")
    public ResponseEntity<List<Pensum>> obtenerActivos() {
        return ResponseEntity.ok(pensumService.obtenerActivos());
    }

    @PostMapping
    public ResponseEntity<Pensum> crear(@RequestBody Pensum pensum) {
        return ResponseEntity.ok(pensumService.crear(pensum));
    }
}
