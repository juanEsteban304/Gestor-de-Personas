package co.com.ceiba.adnceiba.domain.port.out;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.model.PersonaBusquedaAvanzada;

public interface PersonaRepositorioConsultaPuerto {

    List<Persona> listarOrdenadosPorApellido();

    Optional<Persona> buscarPorId(Long id);

    boolean existeEmailParaOtroId(String email, Long idExcluido);

    Page<Persona> busquedaAvanzada(PersonaBusquedaAvanzada personaBusquedaAvanzada, Pageable pageable);
}