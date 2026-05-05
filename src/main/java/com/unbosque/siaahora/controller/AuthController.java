package com.unbosque.siaahora.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.unbosque.siaahora.entity.AdministrativoAcademico;
import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.repository.AdministrativoAcademicoRepository;
import com.unbosque.siaahora.repository.DocenteRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AdministrativoAcademicoRepository adminRepo;

    @Autowired
    private DocenteRepository docenteRepo;

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");

        // Buscar en administrativos
        Optional<AdministrativoAcademico> admin = adminRepo.findByEmailAndPassword(email, password);
        if (admin.isPresent()) {
            Map<String, Object> res = new HashMap<>();
            res.put("rol", "ADMINISTRATIVO");
            res.put("id", admin.get().getId());
            res.put("nombre", admin.get().getNombre());
            return ResponseEntity.ok(res);
        }

        // Buscar en docentes
        Optional<Docente> docente = docenteRepo.findByEmailAndPassword(email, password);
        if (docente.isPresent()) {
            Map<String, Object> res = new HashMap<>();
            res.put("rol", "DOCENTE");
            res.put("id", docente.get().getId());
            res.put("nombre", docente.get().getNombre());
            return ResponseEntity.ok(res);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Correo o contraseña incorrectos"));
    }
}