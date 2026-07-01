package co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    @Override
    public Optional<Persona> buscarPorId(Long id) {
        return personaJpaRepositorio.findById(id).map(mapeador::convertirADTO);
    }

    @Override
    public boolean existeEmailParaOtroId(String email, Long idExcluido) {
        return personaJpaRepositorio.existsByEmailAndIdNot(email, idExcluido);
    }

    @Override
    public Persona guardar(Persona persona) {
        PersonaEntidad entidad = mapeador.convertirAEntidad(persona);
        PersonaEntidad guardada = personaJpaRepositorio.save(entidad);
        //loggingRepository.info("Persona guardad correctamente");
        return mapeador.convertirADTO(guardada);
    }

    @Override
    public void eliminar(Long id) {
        personaJpaRepositorio.deleteById(id);
    }

    @Override
    public Page<Persona> busquedaAvanzada(String nombre,String apellido,Integer edad,Pageable pageable) {
        Page<PersonaEntidad> resultado = personaJpaRepositorio
                .findAll(PersonaSpecification.busquedaAvanzada(nombre,apellido,edad),pageable);
        return resultado.map(mapeador::convertirADTO);
    }
}