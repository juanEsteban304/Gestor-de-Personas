package co.com.ceiba.adnceiba.application.service;

import co.com.ceiba.adnceiba.application.mapeador.PersonaMapeador;
import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.in.PersonaComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioComandoPuerto;
import co.com.ceiba.adnceiba.domain.utilidades.MensajesLogDominio;

public class PersonaComandoServicio implements PersonaComandoPuerto {

    private final PersonaConsultaServicio personaConsultaServicio;
    private final PersonaRepositorioComandoPuerto repositorioComando;   
    private final PersonaValidador personaValidador;
    private final PersonaMapeador personaMapeador;
    private final LogginRepositoryPuerto logginRepositoryPuerto;

    public PersonaComandoServicio(PersonaConsultaServicio personaConsultaServicio,
                                  PersonaRepositorioComandoPuerto repositorioComando,
                                  PersonaValidador personaValidador,
                                  PersonaMapeador personaMapeador,
                                  LogginRepositoryPuerto logginRepositoryPuerto) { 
        this.personaConsultaServicio = personaConsultaServicio;
        this.repositorioComando = repositorioComando;
        this.personaValidador = personaValidador;
        this.personaMapeador = personaMapeador;
        this.logginRepositoryPuerto = logginRepositoryPuerto;
    }

    @Override
    public Persona crearPersona(Persona persona) {
        logginRepositoryPuerto.info(MensajesLogDominio.CREANDO_PERSONA,persona.toString());
        personaValidador.validarEmailUnico(persona.getEmail(), 0L);
        Persona personaGuardada = repositorioComando.guardar(persona);
        logginRepositoryPuerto.info(MensajesLogDominio.PERSONA_CREADA, personaGuardada.toString());
        return personaGuardada;
    }

    @Override
    public Persona actualizarPersona(Long id, Persona personaActualizada) {
        logginRepositoryPuerto.info(MensajesLogDominio.ACTUALIZANDO_PERSONA, id);
        Persona personaExistente = personaConsultaServicio.buscarPersonaPorId(id);
        personaValidador.validarEmailUnico(personaActualizada.getEmail(), id);
        personaMapeador.actualizarEntidadDesdeDTO(personaExistente , personaActualizada);
        Persona personaGuardada = repositorioComando.guardar(personaExistente);
        logginRepositoryPuerto.info(MensajesLogDominio.PERSONA_ACTUALIZADA, personaGuardada.toString());
        return personaGuardada;
    }

    @Override
    public void eliminarPersona(Long id) {
        logginRepositoryPuerto.info(MensajesLogDominio.ELIMINANDO_PERSONA, id);
        personaConsultaServicio.buscarPersonaPorId(id);
        repositorioComando.eliminar(id);
        logginRepositoryPuerto.info(MensajesLogDominio.PERSONA_ELIMINADA, id);
    }
}