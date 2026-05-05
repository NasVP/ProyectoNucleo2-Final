package com.unbosque.siaahora.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parametrizacion_grupo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParametrizacionGrupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String semestre;
    private Integer totalGrupos;
    private Integer gruposManana;
    private Integer gruposTarde;
    private Integer gruposNoche;

    @ManyToOne
    @JoinColumn(name = "asignatura_codigo")
    private Asignatura asignatura;
}