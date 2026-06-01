package co.com.ceiba.adnceiba.service;

import java.util.List;

import co.com.ceiba.adnceiba.dto.PersonaDTO;

public interface PersonaServicioPuerto {

    PersonaDTO crearPersona(PersonaDTO personaDTO);

    List<PersonaDTO> listarPersonas();

    PersonaDTO buscarPersonaPorId(Long id);

    PersonaDTO actualizarPersona(Long id,
                                  PersonaDTO personaDTO);

    void eliminarPersona(Long id);
}