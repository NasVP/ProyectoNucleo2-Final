package com.unbosque.siaahora.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "horario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Horario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String semestre;
    private String estado;
    private LocalDate fechaGeneracion;
    private Boolean publicado;


@OneToMany(mappedBy = "horario")
private List<Grupo> grupos = new ArrayList<>();
public void agregarGrupo(Grupo g) {
    this.grupos.add(g);
    g.setHorario(this);
}

@JsonIgnore
@OneToMany(mappedBy = "horario", cascade = CascadeType.ALL)
private List<ConflictoHorario> conflictos = new ArrayList<>();

public void agregarConflicto(ConflictoHorario c) {
    this.conflictos.add(c);
    c.setHorario(this);

}


}
