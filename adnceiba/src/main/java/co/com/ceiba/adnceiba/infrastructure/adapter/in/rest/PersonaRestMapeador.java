package co.com.ceiba.adnceiba.infrastructure.adapter.in.rest;

import org.springframework.stereotype.Component;

import co.com.ceiba.adnceiba.domain.model.Persona;

@Component
public class PersonaRestMapeador {

    public Persona convertirAEntidad(PersonaDTO dto) {
        return new Persona(
            null,
            dto.getNombre(),
            dto.getApellido(),
            dto.getEmail(),
            dto.getFechaNacimiento()
        );
    }

    public PersonaDTO convertirADTO(Persona persona) {
        return new PersonaDTO(
            persona.getId(),
            persona.getNombre(),
            persona.getApellido(),
            persona.getEmail(),
            persona.getFechaNacimiento()
        );
    }
}