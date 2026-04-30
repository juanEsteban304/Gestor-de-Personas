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
import co.com.ceiba.adnceiba.mapeador.PersonaMapeador;
import co.com.ceiba.adnceiba.repository.PersonaRepository;

@Service
public class PersonaService {

    private static final String MENSAJE_ERROR_PERSONA_NO_ENCONTRADA = "Persona no encontrada con el ID ingresado";
    private static final String SORTEAR_POR_APELLIDO = "apellido";
    private static final String MENSAJE_EMAIL_YA_EN_USO = "El Email ya esta en uso";
    private final PersonaRepository personaRepository;
    private final PersonaMapeador personaMapeador;
    @SuppressWarnings("null") //anotación para ignorar las recomendaciones
    private Persona buscarPersonaOLanzarExcepcion(Long id) {            
        return personaRepository.findById(id)                            
             .orElseThrow(() -> new DataNotFoundException(MENSAJE_ERROR_PERSONA_NO_ENCONTRADA)); 
    }

    // Inyección de dependencias
    public PersonaService(PersonaRepository personaRepository, PersonaMapeador personaMapeador) {
        this.personaRepository = personaRepository;
        this.personaMapeador = personaMapeador;
    }

    @SuppressWarnings("null")//anotación para ignorar las recomendaciones
    public PersonaDTO crearPersona(PersonaDTO personaDTO) {
        Persona persona = personaMapeador.convertirAEntidad(personaDTO); 
        Persona personaGuardada = personaRepository.save(persona);
        return personaMapeador.convertirADTO(personaGuardada);           
    }
    
    public List<PersonaDTO> listarPersonas(){
        List<Persona> listaPersonasEntidad = personaRepository.findAll(
            Sort.by(Sort.Direction.ASC, SORTEAR_POR_APELLIDO)
        );
        return listaPersonasEntidad.stream()
                .map(personaMapeador::convertirADTO)
                .collect(Collectors.toList());
    }

    public PersonaDTO buscarPersonaPorId(@NonNull Long id){
        Persona persona = buscarPersonaOLanzarExcepcion(id);
        return personaMapeador.convertirADTO(persona);
    }

    public PersonaDTO actualizarPersona(@NonNull Long id,PersonaDTO personaDTO){ 
        Persona persona = buscarPersonaOLanzarExcepcion(id);
            
                boolean emailEnUso = personaRepository.existsByEmailAndIdNot(
                    personaDTO.getEmail(), id);

                    if (emailEnUso){
                        throw  new EmailException(MENSAJE_EMAIL_YA_EN_USO);
                    }
                    persona.setNombre(personaDTO.getNombre());
                    persona.setApellido(personaDTO.getApellido());
                    persona.setEmail(personaDTO.getEmail());
                    persona.setFechaNacimiento(personaDTO.getFechaNacimiento());

                Persona personaActualizada = personaRepository.save(persona);

         return personaMapeador.convertirADTO(personaActualizada);
    }

    public void eliminarPersona(@NonNull Long id){
        buscarPersonaOLanzarExcepcion(id);
        personaRepository.deleteById(id);
    }
}