package co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.model.PersonaBusquedaAvanzada;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto;
import co.com.ceiba.adnceiba.infrastructure.utilidades.MensajesLogInfra;

@Component
public class PersonaRepositorioAdaptador
        implements PersonaRepositorioConsultaPuerto, PersonaRepositorioComandoPuerto {

    private static final String SORTEAR_POR_APELLIDO = "apellido";

    private final PersonaJpaRepositorio personaJpaRepositorio;
    private final PersonaEntidadMapeador mapeador;
    private final LogginRepositoryPuerto logginRepositoryPuerto;

    public PersonaRepositorioAdaptador(PersonaJpaRepositorio personaJpaRepositorio,
            PersonaEntidadMapeador mapeador,
            LogginRepositoryPuerto logginRepositoryPuerto) {
        this.personaJpaRepositorio = personaJpaRepositorio;
        this.mapeador = mapeador;
        this.logginRepositoryPuerto = logginRepositoryPuerto;
    }

    /*
     * @Override
     * public List<Persona> listarOrdenadosPorApellido() {
     * logginRepositoryPuerto.info(MensajesLogInfra.LISTAR_PERSONA);
     * return personaJpaRepositorio
     * .findAll(Sort.by(Sort.Direction.ASC, SORTEAR_POR_APELLIDO))
     * .stream()
     * .map(mapeador::convertirADTO)
     * .toList();
     * }
     */

    @Override
    public List<Persona> listarOrdenadosPorApellido() {
        logginRepositoryPuerto.info(MensajesLogInfra.LISTAR_PERSONA);
        List<Persona> personasEncontradas = personaJpaRepositorio
                .findAll(Sort.by(Sort.Direction.ASC, SORTEAR_POR_APELLIDO))
                .stream()
                .map(mapeador::convertirADTO)
                .toList();
        logginRepositoryPuerto.info(MensajesLogInfra.TOTAL_PERSONAS + personasEncontradas.size());
        return personasEncontradas;
    }

    @Override
    public Optional<Persona> buscarPorId(Long id) {
        logginRepositoryPuerto.info(MensajesLogInfra.BUACANDO_PERSONA_ID + id);
        return personaJpaRepositorio.findById(id).map(mapeador::convertirADTO);
    }

    @Override
    public boolean existeEmailParaOtroId(String email, Long idExcluido) {
        logginRepositoryPuerto.info(MensajesLogInfra.CONFIRMANDO_EMAIL + email);
        return personaJpaRepositorio.existsByEmailAndIdNot(email, idExcluido);
    }

    @Override
    public Persona guardar(Persona persona) {
        PersonaEntidad entidad = mapeador.convertirAEntidad(persona);
        PersonaEntidad guardada = personaJpaRepositorio.save(entidad);
        logginRepositoryPuerto.info(MensajesLogInfra.PERSISTENCIA_PERSONA, persona.toString());
        return mapeador.convertirADTO(guardada);
    }

    @Override
    public void eliminar(Long id) {
        logginRepositoryPuerto.info(MensajesLogInfra.ELIMINAR_PERSONA + id);
        personaJpaRepositorio.deleteById(id);
    }

    @Override
    public Page<Persona> busquedaAvanzada(PersonaBusquedaAvanzada personaBusquedaAvanzada, Pageable pageable) {
        logginRepositoryPuerto.info(MensajesLogInfra.BUSQUEDA);
        Page<PersonaEntidad> resultado = personaJpaRepositorio
                .findAll(PersonaSpecification.busquedaAvanzada(personaBusquedaAvanzada), pageable);
        return resultado.map(mapeador::convertirADTO);
    }
}