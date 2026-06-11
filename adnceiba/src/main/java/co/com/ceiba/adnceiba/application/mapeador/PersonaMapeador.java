package co.com.ceiba.adnceiba.application.mapeador;

import co.com.ceiba.adnceiba.domain.model.Persona;

public class PersonaMapeador {
  
    public void actualizarEntidadDesdeDTO(
            Persona personaexistente, Persona personaactualizada) {
        personaexistente.setNombre(personaactualizada.getNombre());
        personaexistente.setApellido(personaactualizada.getApellido());
        personaexistente.setEmail(personaactualizada.getEmail());
        personaexistente.setFechaNacimiento(personaactualizada.getFechaNacimiento());
    }
}
