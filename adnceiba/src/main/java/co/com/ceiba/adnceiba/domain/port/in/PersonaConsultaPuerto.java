package co.com.ceiba.adnceiba.domain.port.in;

import java.util.List;

import co.com.ceiba.adnceiba.domain.model.Persona;

// Solo operaciones que leen datos — no modifican nada.
public interface PersonaConsultaPuerto {

    List<Persona> listarPersonas();

    Persona buscarPersonaPorId(Long id);
}