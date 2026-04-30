package co.com.ceiba.adnceiba.mapeador;

import org.springframework.stereotype.Component;

import co.com.ceiba.adnceiba.domain.Persona;
import co.com.ceiba.adnceiba.dto.PersonaDTO;

@Component
public class PersonaMapeador {

    // DTO → Entidad (para CREAR nueva persona)
    public Persona convertirAEntidad(PersonaDTO dto) {
        return new Persona(
            null,
            dto.getNombre(),
            dto.getApellido(),
            dto.getEmail(),
            dto.getFechaNacimiento()
        );
    }

    // Entidad → DTO (para retornar al cliente)
    public PersonaDTO convertirADTO(Persona persona) {
        return new PersonaDTO(
            persona.getId(),
            persona.getNombre(),
            persona.getApellido(),
            persona.getEmail(),
            persona.getFechaNacimiento()
        );
    }

    // DTO → Entidad existente (para ACTUALIZAR persona)
    public void actualizarEntidadDesdeDTO(
            Persona persona, PersonaDTO dto) {
        persona.setNombre(dto.getNombre());
        persona.setApellido(dto.getApellido());
        persona.setEmail(dto.getEmail());
        persona.setFechaNacimiento(dto.getFechaNacimiento());
    }
}


