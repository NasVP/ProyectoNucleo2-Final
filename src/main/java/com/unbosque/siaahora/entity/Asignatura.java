package com.unbosque.siaahora.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unbosque.siaahora.enums.AreaConocimiento;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "asignatura")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Asignatura {

    @Id
    private String codigo;

    private String nombre;
    private Integer totalCreditos;
    private Integer horasSemanales;
    private String tipoAulaRequerida;

    private Integer semestreAcademico;

    @Enumerated(EnumType.STRING)
    private AreaConocimiento areaConocimiento;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "pensum_id")
    private Pensum pensum;

}
