package co.com.ceiba.adnceiba.application.service;

import java.util.List;

import co.com.ceiba.adnceiba.domain.exception.DataNotFoundException;
import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.in.PersonaConsultaPuerto;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto;
import co.com.ceiba.adnceiba.domain.utilidades.MensajesLogDominio;

public class PersonaConsultaServicio implements PersonaConsultaPuerto {

    private static final String MENSAJE_ERROR = "Persona no encontrada con el ID ingresado: ";

    private final PersonaRepositorioConsultaPuerto repositorioConsulta;
    private final LogginRepositoryPuerto logging;

    public PersonaConsultaServicio(PersonaRepositorioConsultaPuerto repositorioConsulta, LogginRepositoryPuerto logging) {
        this.repositorioConsulta = repositorioConsulta;
        this.logging = logging;
    }

    @Override
    public List<Persona> listarPersonas() {
        logging.info(MensajesLogDominio.SERVICIO_LISTAR_PERSONA);
        return repositorioConsulta.listarOrdenadosPorApellido();
    }

    @Override
    public Persona buscarPersonaPorId(Long id) {
        logging.info(MensajesLogDominio.BUSCANDO_PERSONA_ID, id);
        return repositorioConsulta.buscarPorId(id)
                .orElseThrow(() -> new DataNotFoundException(MENSAJE_ERROR + id));
    }
}