package com.unbosque.siaahora.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "restriccion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Restriccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String semestre;
    private String descripcion;
    private Boolean esDura;  
    private Boolean activa;
    private String tipo;         
    private String valorParametro; 
}
