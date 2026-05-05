package com.unbosque.siaahora.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "grupo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigo;
    private String semestre;
    private Integer cupoMaximo;
    private Integer estudiantesMatriculados;
    private String estado;
    private Boolean asignacionManual;
    private Boolean asignacionFueraEspecialidad;
    private String turno;

    @ManyToOne
    @JoinColumn(name = "pensum_id")
    private Pensum pensum;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "horario_id")
    private Horario horario;

    @ManyToOne
    @JoinColumn(name = "docente_id")
    private Docente docente;

    @ManyToOne
    @JoinColumn(name = "asignatura_codigo")
    private Asignatura asignatura;

    @ManyToOne
    @JoinColumn(name = "franja_id")
    private FranjaHoraria franja;

    @ManyToOne
    @JoinColumn(name = "administrativo_academico_id")
    private AdministrativoAcademico administrativo;

}
