package co.com.ceiba.adnceiba.domain.port.in;

import co.com.ceiba.adnceiba.domain.model.Persona;

// Solo operaciones que modifican el estado del sistema.
public interface PersonaComandoPuerto {

    Persona crearPersona(Persona persona);

    Persona actualizarPersona(Long id, Persona persona);

    void eliminarPersona(Long id);
}