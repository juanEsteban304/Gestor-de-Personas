package co.com.ceiba.adnceiba.application.mapeador;

import java.time.LocalDate;

import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.model.PersonaBusquedaAvanzada;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.domain.utilidades.MensajesLogDominio;

public class PersonaMapeador {
  
    private final LogginRepositoryPuerto logginRepositoryPuerto;

    public PersonaMapeador(LogginRepositoryPuerto logginRepositoryPuerto){
        this.logginRepositoryPuerto = logginRepositoryPuerto;
    }

    public void actualizarEntidadDesdeDTO(
            Persona personaexistente, Persona personaactualizada) {
                logginRepositoryPuerto.info(MensajesLogDominio.ACTUALIZANDO_PERSONA_ENTIDAD,personaactualizada.toString());
        personaexistente.setNombre(personaactualizada.getNombre());
        personaexistente.setApellido(personaactualizada.getApellido());
        personaexistente.setEmail(personaactualizada.getEmail());
        personaexistente.setFechaNacimiento(personaactualizada.getFechaNacimiento());
    }

    public PersonaBusquedaAvanzada mapearPersonaBusquedaAvanzada(String nombre, String apellido, LocalDate fechaInicial, LocalDate fechaFinal){
        return new PersonaBusquedaAvanzada(nombre, apellido, fechaInicial, fechaFinal);

    }
}
