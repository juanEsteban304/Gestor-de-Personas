package co.com.ceiba.adnceiba.service;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import co.com.ceiba.adnceiba.domain.Persona;
import co.com.ceiba.adnceiba.dto.PersonaDTO;
import co.com.ceiba.adnceiba.repository.PersonaRepository;

@Service //Logiaca del negocio
public class PersonaService {

    private final PersonaRepository personaRepository;

    // Inyección de dependencias por constructor (buena práctica)
    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    public PersonaDTO crearPersona(PersonaDTO personaDTO) {//metodo para crear una perosna recibe y retorna DTO
        // 1. Convertir DTO → Entity
        Persona persona = optenerPersona(personaDTO);

        // 2. Guardar en base de datos
        Persona personaGuardada = personaRepository.save(persona);

        // 3. Convertir Entity → DTO para retornar
        return mapearPersonaADTO(personaGuardada);
    }

    private PersonaDTO mapearPersonaADTO(Persona personaGuardada) {
        return new PersonaDTO(
            personaGuardada.getId(),
            personaGuardada.getNombre(),
            personaGuardada.getApellido(),
            personaGuardada.getEmail(),
            personaGuardada.getFechaNacimiento()
            // se hace doble conversión por temas de Seguridad, Control y Escalabilidad
        );
    }
    @NonNull
    private Persona optenerPersona(PersonaDTO personaDTO) {
        return new Persona(
            null,
            personaDTO.getNombre(),
            personaDTO.getApellido(),
            personaDTO.getEmail(),
            personaDTO.getFechaNacimiento()
        );
    }
}