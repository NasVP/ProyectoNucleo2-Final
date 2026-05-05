package com.unbosque.siaahora.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unbosque.siaahora.entity.Pensum;

@Repository
public interface PensumRepository extends JpaRepository<Pensum, Long> {
    List<Pensum> findByActivoTrue();
}
