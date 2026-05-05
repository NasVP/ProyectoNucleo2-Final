package com.unbosque.siaahora.service;

import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.enums.MotivoConflicto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResultadoAsignacion {

    private boolean exitoso;
    private Docente docente;
    private FranjaHoraria franja;
    private MotivoConflicto motivo;
    private String descripcion;
    private boolean fueraEspecialidad;

    public static ResultadoAsignacion exito(Docente d, FranjaHoraria f) {
        ResultadoAsignacion r = new ResultadoAsignacion();
        r.setExitoso(true);
        r.setDocente(d);
        r.setFranja(f);
        return r;
    }

    public static ResultadoAsignacion fallo(MotivoConflicto motivo, String desc) {
        ResultadoAsignacion r = new ResultadoAsignacion();
        r.setExitoso(false);
        r.setMotivo(motivo);
        r.setDescripcion(desc);
        return r;
    }

    public static ResultadoAsignacion sinResultado() {
        ResultadoAsignacion r = new ResultadoAsignacion();
        r.setExitoso(false);
        return r;
    }
}