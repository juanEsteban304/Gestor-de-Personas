package co.com.ceiba.adnceiba.domain.port.in;

import co.com.ceiba.adnceiba.domain.model.Persona;

public interface PersonaComandoPuerto {

    Persona crearPersona(Persona persona);

    Persona actualizarPersona(Long id, Persona persona);

    void eliminarPersona(Long id);
}