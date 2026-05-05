package com.unbosque.siaahora.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "franja_horaria")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FranjaHoraria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String diaSemana; 
    private String horaInicio; 
    private String horaFin;    
    private Boolean bloqueado;  
    private String turno;
}
