package com.unbosque.siaahora.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.unbosque.siaahora.entity.AdministrativoAcademico;
import com.unbosque.siaahora.repository.AdministrativoAcademicoRepository;


import java.util.List;

@RestController
@RequestMapping("/api/administrativos")
@CrossOrigin(origins = "*") 
public class AdministrativoController {

    @Autowired
    private AdministrativoAcademicoRepository repo;

    @PostMapping
    public AdministrativoAcademico crear(
            @RequestBody AdministrativoAcademico admin) {
        return repo.save(admin);
    }

    @GetMapping
    public List<AdministrativoAcademico> listar() {
        return repo.findAll();
    }
}