package co.com.ceiba.adnceiba.service;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Sort;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import co.com.ceiba.adnceiba.domain.Persona;
import co.com.ceiba.adnceiba.dto.PersonaDTO;
import co.com.ceiba.adnceiba.exception.DataNotFoundException;
import co.com.ceiba.adnceiba.exception.EmailException;
import co.com.ceiba.adnceiba.repository.PersonaRepository;
//import jakarta.validation.constraints.NotNull;

@Service //Logiaca del negocio
public class PersonaService {

    private static final String MENSAJE_ERROR_PERSONA_NO_ENCONTRADA = "Persona no encontrada";
    private static final String SORTEAR_POR_APELLIDO = "apellido";
    private final PersonaRepository personaRepository;

    // Inyección de dependencias por constructor (buena práctica)
    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    //Crear persona
    public PersonaDTO crearPersona(PersonaDTO personaDTO) {//metodo para crear una perosna recibe y retorna DTO
        // 1. Convertir DTO → Entity
        Persona persona = optenerPersona(personaDTO);

        // 2. Guardar en base de datos
        Persona personaGuardada = personaRepository.save(persona);

        // 3. Convertir Entity → DTO para retornar
        return mapearPersonaADTO(personaGuardada);
    }

    private PersonaDTO mapearPersonaADTO(Persona persona) {
        return new PersonaDTO(
            persona.getId(),
            persona.getNombre(),
            persona.getApellido(),
            persona.getEmail(),
            persona.getFechaNacimiento()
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

    //Listar Personas
    public List<PersonaDTO> listarPersonas(){
        List<Persona> listaPersonasEntidad = personaRepository.findAll(
            Sort.by(Sort.Direction.ASC, SORTEAR_POR_APELLIDO)
        );

        return listaPersonasEntidad.stream()
                .map(this::mapearPersonaADTO)
                .collect(Collectors.toList());

    }

    //Buscar por id
    public PersonaDTO buscarPersonaPorId(@NonNull Long id){
        Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException(MENSAJE_ERROR_PERSONA_NO_ENCONTRADA));
        return mapearPersonaADTO(persona);
    }

    //Actualizar Lista
    public PersonaDTO actualizarPersona(@NonNull Long id,PersonaDTO personaDTO){
        Persona persona;
        
        persona = personaRepository.findById(id)
                .orElseThrow(()-> new DataNotFoundException("Persona no encontrata con el id: " + id));
            
                boolean emailEnUso = personaRepository.existsByEmailAndIdNot(
                    personaDTO.getEmail(), id);

                    if (emailEnUso){
                        throw  new EmailException("El Email ya esta en uso");
                    }
                    persona.setNombre(personaDTO.getNombre());
                    persona.setApellido(personaDTO.getApellido());
                    persona.setEmail(personaDTO.getEmail());
                    persona.setFechaNacimiento(personaDTO.getFechaNacimiento());

                Persona personaActualizada = personaRepository.save(persona);

         return mapearPersonaADTO(personaActualizada);
    }

    //Eliminar Persona
    public void eliminarPersona(@NonNull Long id){

        personaRepository.findById(id)
            .orElseThrow(()-> new DataNotFoundException("La Persona con id " + id + " no se puede eliminar porque no existe"));
        personaRepository.deleteById(id);
    }
}