package com.unbosque.siaahora.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unbosque.siaahora.enums.MotivoConflicto;

@Entity
@Table(name = "conflicto_horario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConflictoHorario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String semestre;

    @Enumerated(EnumType.STRING)
    private MotivoConflicto motivo;

    private String descripcion;
    private String estado; 
    private LocalDateTime fechaDeteccion;
    private LocalDateTime fechaResolucion;

    @JsonIgnore
 @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
@JoinColumn(name = "grupo_id")
private Grupo grupo;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "horario_id")
    private Horario horario;

    @ManyToOne
    @JoinColumn(name = "administrativo_id")
    private AdministrativoAcademico resueltoPor;

}
