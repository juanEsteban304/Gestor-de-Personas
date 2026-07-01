package co.com.ceiba.adnceiba.application.service;

import co.com.ceiba.adnceiba.application.mapeador.PersonaMapeador;
import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.in.PersonaComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioComandoPuerto;

public class PersonaComandoServicio implements PersonaComandoPuerto {

    private final PersonaConsultaServicio personaConsultaServicio;
    private final PersonaRepositorioComandoPuerto repositorioComando;   
    private final PersonaValidador personaValidador;
    private final PersonaMapeador personaMapeador;
    //private final LogginRepository logginRepository;

    public PersonaComandoServicio(PersonaConsultaServicio personaConsultaServicio,
                                  PersonaRepositorioComandoPuerto repositorioComando,
                                  PersonaValidador personaValidador,
                                  PersonaMapeador personaMapeador) { //se inyecta loggin repository
        this.personaConsultaServicio = personaConsultaServicio;
        this.repositorioComando = repositorioComando;
        this.personaValidador = personaValidador;
        this.personaMapeador = personaMapeador;
    }

    @Override
    public Persona crearPersona(Persona persona) {
       // logginRepository.info("creando la persona",persona.toString());
        personaValidador.validarEmailUnico(persona.getEmail(), 0L);
        return repositorioComando.guardar(persona);
    }

    @Override
    public Persona actualizarPersona(Long id, Persona personaActualizada) {
        Persona personaExistente = personaConsultaServicio.buscarPersonaPorId(id);
        personaValidador.validarEmailUnico(personaActualizada.getEmail(), id);
        personaMapeador.actualizarEntidadDesdeDTO(personaExistente , personaActualizada);
        return repositorioComando.guardar(personaExistente);
    }

    @Override
    public void eliminarPersona(Long id) {
        personaConsultaServicio.buscarPersonaPorId(id);
        repositorioComando.eliminar(id);
    }
}