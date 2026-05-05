package com.unbosque.siaahora.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "disponibilidad")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Disponibilidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String diaSemana;
    private String franjaInicio;
    private String estadoBloque;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "docente_id")
    private Docente docente;
}
