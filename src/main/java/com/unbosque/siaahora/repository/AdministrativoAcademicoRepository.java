package com.unbosque.siaahora.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.unbosque.siaahora.entity.AdministrativoAcademico;

public interface AdministrativoAcademicoRepository 
        extends JpaRepository<AdministrativoAcademico, Long> {
    List<AdministrativoAcademico> findByRol(String rol);
    Optional<AdministrativoAcademico> findByEmailAndPassword(String email, String password);
}