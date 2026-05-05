package com.unbosque.siaahora.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unbosque.siaahora.enums.AreaConocimiento;
@Entity
@Table(name = "docente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Docente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String tipoVinculacion; 
    private Integer cargaMaxHoras;
    private Integer cargaActualHoras;
    private String estado;   
    private String email;
    private String password; 
    
    @Enumerated(EnumType.STRING)
    private AreaConocimiento especialidad;

    @JsonIgnore
@OneToMany(mappedBy = "docente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
private List<Disponibilidad> disponibilidades = new ArrayList<>();


   @JsonIgnore
@ManyToMany
private List<Asignatura> asignaturas = new ArrayList<>();



}