package co.com.ceiba.adnceiba.domain.port.out;

import java.util.List;
import java.util.Optional;

import co.com.ceiba.adnceiba.domain.model.Persona;

// Solo operaciones de lectura. PersonaConsultaServicio dependerá únicamente de este puerto.
public interface PersonaRepositorioConsultaPuerto {

    List<Persona> listarOrdenadosPorApellido();

    Optional<Persona> buscarPorId(Long id);

    boolean existeEmailParaOtroId(String email, Long idExcluido);
}