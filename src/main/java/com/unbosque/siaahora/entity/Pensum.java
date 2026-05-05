package com.unbosque.siaahora.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pensum")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pensum {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre; 
    private String version; 
    private Boolean activo;

@JsonIgnore
@OneToMany(mappedBy = "pensum")
private List<Asignatura> asignaturas = new ArrayList<>();

    
}