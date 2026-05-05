package com.unbosque.siaahora.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "administrativo_academico")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdministrativoAcademico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String email;
    private String rol;   
    private String password;


    @OneToMany(mappedBy = "administrativo", fetch = FetchType.LAZY)
    private List<Grupo> grupos = new ArrayList<>();
}