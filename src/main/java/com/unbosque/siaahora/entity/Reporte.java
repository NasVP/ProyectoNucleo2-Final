package com.unbosque.siaahora.entity;
import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "reporte")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String semestre;     
    private String formato;       
    private LocalDate fechaGeneracion;
    @ManyToOne
    @JoinColumn(name = "horario_id")
    private Horario horario;
}