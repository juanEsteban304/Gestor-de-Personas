package co.com.ceiba.adnceiba.service;

import java.util.List;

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
public class PersonaService implements PersonaServicioPuerto{

    private static final String MENSAJE_ERROR_PERSONA_NO_ENCONTRADA = "Persona no encontrada con el ID ingresado: ";
    private static final String SORTEAR_POR_APELLIDO = "apellido";
    private static final String MENSAJE_EMAIL_YA_EN_USO = "El Email ya esta en uso";
    private final PersonaRepository personaRepository;
    private final PersonaMapeador personaMapeador;

    @SuppressWarnings("null") //anotación para ignorar las recomendaciones
    private Persona buscarPersonaOLanzarExcepcion(Long id) {            
        return personaRepository.findById(id)                            
             .orElseThrow(() -> new DataNotFoundException(MENSAJE_ERROR_PERSONA_NO_ENCONTRADA + id)); 
    }

    private  void validarEmailUnico(String email, long idExcluido){
        if (personaRepository.existsByEmailAndIdNot(
                email, idExcluido)){
            throw  new EmailException(MENSAJE_EMAIL_YA_EN_USO);
         }
    }

    // Inyección de dependencias
    public PersonaService(PersonaRepository personaRepository, PersonaMapeador personaMapeador) {
        this.personaRepository = personaRepository;
        this.personaMapeador = personaMapeador;
    }

    @Override
    @SuppressWarnings("null")//anotación para ignorar las recomendaciones
    public PersonaDTO crearPersona(PersonaDTO personaDTO) {
        validarEmailUnico(personaDTO.getEmail(), 0L);
        Persona persona = personaMapeador.convertirAEntidad(personaDTO); 
        Persona personaGuardada = personaRepository.save(persona);
        return personaMapeador.convertirADTO(personaGuardada);           
    }
    
    @Override
    public List<PersonaDTO> listarPersonas(){
        List<Persona> listaPersonasEntidad = personaRepository.findAll(
            Sort.by(Sort.Direction.ASC, SORTEAR_POR_APELLIDO)
        );
        return listaPersonasEntidad.stream()
                .map(personaMapeador::convertirADTO)
                .toList();
    }

    @Override
    public PersonaDTO buscarPersonaPorId(Long id){
        Persona persona = buscarPersonaOLanzarExcepcion(id);
        return personaMapeador.convertirADTO(persona);
    }

    @Override
    @SuppressWarnings("null")
    public PersonaDTO actualizarPersona(@NonNull Long id,PersonaDTO personaDTO){ 
        Persona persona = buscarPersonaOLanzarExcepcion(id);
        validarEmailUnico(personaDTO.getEmail(), id);
        personaMapeador.actualizarEntidadDesdeDTO(persona, personaDTO);
        Persona personaActualizada = personaRepository.save(persona);
        return personaMapeador.convertirADTO(personaActualizada);
    }

    @Override
    @SuppressWarnings("null")
    public void eliminarPersona(Long id){
        buscarPersonaOLanzarExcepcion(id);
        personaRepository.deleteById(id);
    }

}