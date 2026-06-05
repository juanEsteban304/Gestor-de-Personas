package co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence;

import org.springframework.stereotype.Component;

import co.com.ceiba.adnceiba.domain.model.Persona;

@Component
public class PersonaEntidadMapeador {

    //crear nueva persona
    public PersonaEntidad convertirAEntidad(Persona persona) {
        return new PersonaEntidad(
                persona.getId(),
                persona.getNombre(),
                persona.getApellido(),
                persona.getEmail(),
                persona.getFechaNacimiento()
        );
    }

    // Retorna a DTO
    public Persona convertirADTO(PersonaEntidad entidad) {
        return new Persona(
                entidad.getId(),
                entidad.getNombre(),
                entidad.getApellido(),
                entidad.getEmail(),
                entidad.getFechaNacimiento()
        );
    }
}