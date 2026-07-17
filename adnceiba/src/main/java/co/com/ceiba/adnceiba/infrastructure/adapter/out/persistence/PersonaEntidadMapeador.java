package co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence;

import org.springframework.stereotype.Component;

import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.infrastructure.utilidades.MensajesLogInfra;

@Component
public class PersonaEntidadMapeador {

    private final LogginRepositoryPuerto logginRepositoryPuerto;

    public PersonaEntidadMapeador(LogginRepositoryPuerto logginRepositoryPuerto) {
        this.logginRepositoryPuerto = logginRepositoryPuerto;
    }

    public PersonaEntidad convertirAEntidad(Persona persona) {
        logginRepositoryPuerto.info(MensajesLogInfra.CONVIRTIENDO_ENTIDAD, persona.toString());
        return new PersonaEntidad(
                persona.getId(),
                persona.getNombre(),
                persona.getApellido(),
                persona.getEmail(),
                persona.getFechaNacimiento());
    }

    public Persona convertirADTO(PersonaEntidad entidad) {
        logginRepositoryPuerto.info(MensajesLogInfra.CONVIRTIENDO_DTO, entidad.toString());
        return new Persona(
                entidad.getId(),
                entidad.getNombre(),
                entidad.getApellido(),
                entidad.getEmail(),
                entidad.getFechaNacimiento());
    }
}