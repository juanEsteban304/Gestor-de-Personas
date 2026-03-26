package co.com.ceiba.adnceiba.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Sort;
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
    

    public List<PersonaDTO> listarPersonas() {
        // Esta parte lo que hace es tare a todas las perosnas de la BD ordenadas de A-Z
        List<Persona> personas = personaRepository.findAll(
            Sort.by(Sort.Direction.ASC, "apellido")
        );

        // Esta parte lo que hace es convertir cada persona a PersonaDTO
        List<PersonaDTO> personasDTO = new ArrayList<>();
        for (Persona persona : personas) {
            personasDTO.add(new PersonaDTO(
                persona.getId(),
                persona.getNombre(),
                persona.getApellido(),
                persona.getEmail(),
                persona.getFechaNacimiento()
            ));
        }

        return personasDTO;
    }
}