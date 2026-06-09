package co.com.ceiba.adnceiba.domain.port.out;

import co.com.ceiba.adnceiba.domain.model.Persona;

// Solo operaciones de escritura.
public interface PersonaRepositorioComandoPuerto {

    Persona guardar(Persona persona);

    void eliminar(Long id);
}