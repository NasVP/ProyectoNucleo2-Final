package com.unbosque.siaahora.service.Observer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unbosque.siaahora.entity.Docente;
import com.unbosque.siaahora.entity.FranjaHoraria;
import com.unbosque.siaahora.entity.Grupo;
import com.unbosque.siaahora.repository.RestriccionRepository;

@Component
public class CargaMaximaObserver implements RestriccionObserver {

    @Autowired private RestriccionRepository restriccionRepo;

    @Override
public boolean validar(Grupo grupo, FranjaHoraria franja, Docente docente) {
    int horasNuevas = docente.getCargaActualHoras()
                    + grupo.getAsignatura().getHorasSemanales();
    boolean resultado = horasNuevas <= docente.getCargaMaxHoras();
    return resultado;
}

    @Override
    public boolean esActiva(String semestre) {
        return !restriccionRepo
            .findByTipoAndActivaTrue("CARGA_MAXIMA_DOCENTE")
            .isEmpty();
    }
    


}