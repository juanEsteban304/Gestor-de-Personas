package co.com.ceiba.adnceiba.infrastructure.adapter.in.rest;

import org.springframework.stereotype.Component;

import co.com.ceiba.adnceiba.domain.model.Pagination;
import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.infrastructure.utilidades.MensajesLogInfra;

@Component
public class PersonaRestMapeador {

    private final LogginRepositoryPuerto logginRepositoryPuerto;

    public PersonaRestMapeador(LogginRepositoryPuerto logginRepositoryPuerto){
        this.logginRepositoryPuerto = logginRepositoryPuerto;
    }

    public Persona convertirAEntidad(PersonaDTO dto) {
        logginRepositoryPuerto.info(MensajesLogInfra.CONVIRTIENDO_PERSONA_A_ENTIDAD, dto.toString());
        return new Persona(
            null,
            dto.getNombre(),
            dto.getApellido(),
            dto.getEmail(),
            dto.getFechaNacimiento()
        );
    }

    public PersonaDTO convertirADTO(Persona persona) {
        logginRepositoryPuerto.info(MensajesLogInfra.CONVIRTIENDO_PERSONA_A_DTO,persona.toString());
        return new PersonaDTO(
            persona.getId(),
            persona.getNombre(),
            persona.getApellido(),
            persona.getEmail(),
            persona.getFechaNacimiento()
        );
    }

    public Pagination convertirPagination(String nombre, String apellido, Integer edad, Integer page, Integer size, String sort){
        return new Pagination(nombre, apellido, edad, page, size, sort);
    }
}