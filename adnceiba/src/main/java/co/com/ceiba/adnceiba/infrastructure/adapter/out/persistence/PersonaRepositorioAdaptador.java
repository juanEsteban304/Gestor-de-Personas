package co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto;

@Component
public class PersonaRepositorioAdaptador
        implements PersonaRepositorioConsultaPuerto, PersonaRepositorioComandoPuerto {

    private static final String SORTEAR_POR_APELLIDO = "apellido";

    private final PersonaJpaRepositorio personaJpaRepositorio;
    private final PersonaEntidadMapeador mapeador;

    public PersonaRepositorioAdaptador(PersonaJpaRepositorio personaJpaRepositorio,
                                       PersonaEntidadMapeador mapeador) {
        this.personaJpaRepositorio = personaJpaRepositorio;
        this.mapeador = mapeador;
    }

    @Override
    public List<Persona> listarOrdenadosPorApellido() {
        return personaJpaRepositorio
                .findAll(Sort.by(Sort.Direction.ASC, SORTEAR_POR_APELLIDO))
                .stream()
                .map(mapeador::convertirADTO)
                .toList();
    }

    @SuppressWarnings("null")
    @Override
    public Optional<Persona> buscarPorId(Long id) {
        return personaJpaRepositorio.findById(id).map(mapeador::convertirADTO);
    }

    @Override
    public boolean existeEmailParaOtroId(String email, Long idExcluido) {
        return personaJpaRepositorio.existsByEmailAndIdNot(email, idExcluido);
    }


    @SuppressWarnings("null")
    @Override
    public Persona guardar(Persona persona) {
        PersonaEntidad entidad = mapeador.convertirAEntidad(persona);
        PersonaEntidad guardada = personaJpaRepositorio.save(entidad);
        return mapeador.convertirADTO(guardada);
    }

    @SuppressWarnings("null")
    @Override
    public void eliminar(Long id) {
        personaJpaRepositorio.deleteById(id);
    }
}