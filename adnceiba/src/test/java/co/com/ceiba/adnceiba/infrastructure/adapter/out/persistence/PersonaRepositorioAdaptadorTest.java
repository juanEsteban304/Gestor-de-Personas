package co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.model.PersonaBusquedaAvanzada;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.infrastructure.utilidades.MensajesLogInfra;
import static co.com.ceiba.adnceiba.testdatabuilder.PersonaBusquedaAvanzadaTestDataBuilder.unaPersonaBusquedaAvanzada;
import static co.com.ceiba.adnceiba.testdatabuilder.PersonaTestDataBuilder.unaPersona;

@ExtendWith(MockitoExtension.class)
public class PersonaRepositorioAdaptadorTest {

    @Mock
    private PersonaJpaRepositorio personaJpaRepositorio;
    @Mock
    private PersonaEntidadMapeador personaEntidadMapeador;
    @Mock
    private LogginRepositoryPuerto logginRepositoryPuerto;
    @InjectMocks
    private PersonaRepositorioAdaptador personaRepositorioAdaptador;

    private static final long ID_EXISTENTE = 1L;
    private static final String EMAIL = "juan.garcia@ceiba.com.co";

     private void compararResultados(Persona esperado, Persona resultado){
        assertEquals(ID_EXISTENTE, resultado.getId());
        assertEquals(esperado.getNombre(), resultado.getNombre());
        assertEquals(esperado.getApellido(), resultado.getApellido());
        assertEquals(esperado.getEmail(), resultado.getEmail());
        assertEquals(esperado.getFechaNacimiento(), resultado.getFechaNacimiento());
    }

    @Test
    @DisplayName("Debe de listar ordenado por apellido, Cuando se llame Listar")
    void debeListarPorApellido_CuandoSeLlameListar(){
        List<PersonaEntidad>  listarPersonaEntidad = List.of(unaPersona().buildEntidad(), unaPersona().buildEntidad());
        List<Persona> listarPersona = List.of(unaPersona().build(), unaPersona().build());
        when(personaJpaRepositorio.findAll(Sort.by(Sort.Direction.ASC, "apellido"))).thenReturn(listarPersonaEntidad);
        when(personaEntidadMapeador.convertirADTO(any(PersonaEntidad.class))).thenReturn(unaPersona().build());

        List<Persona> resultado = personaRepositorioAdaptador.listarOrdenadosPorApellido();

        assertEquals(2, resultado.size());
        compararResultados(listarPersona.get(0), resultado.get(0));
        compararResultados(listarPersona.get(1), resultado.get(1));

        verify(logginRepositoryPuerto).info(MensajesLogInfra.LISTAR_PERSONA);
        verify(personaJpaRepositorio).findAll(Sort.by(Sort.Direction.ASC, "apellido"));
        verify(personaEntidadMapeador, times(2)).convertirADTO(any(PersonaEntidad.class));
    }

    @Test
    @DisplayName("Debe de retornar persona, Cuando se busque por id")
    void debeDeRetornarPersona_CuandoSeBusuePorId(){
        PersonaEntidad personaEntidad = unaPersona().conId(ID_EXISTENTE).buildEntidad();
        Persona personaEnBD = unaPersona().conId(ID_EXISTENTE).build();
    
        when(personaJpaRepositorio.findById(ID_EXISTENTE)).thenReturn(Optional.of(personaEntidad));
        when(personaEntidadMapeador.convertirADTO(personaEntidad)).thenReturn(personaEnBD);

        Optional<Persona> resultado = personaRepositorioAdaptador.buscarPorId(ID_EXISTENTE);

        compararResultados(personaEnBD, resultado.get());

        verify(logginRepositoryPuerto).info(MensajesLogInfra.BUACANDO_PERSONA_ID, ID_EXISTENTE);
        verify(personaJpaRepositorio).findById(ID_EXISTENTE);
        verify(personaEntidadMapeador).convertirADTO(personaEntidad);
    }

    @Test
    @DisplayName("Debe retornar true cuando el email pertenece a otro ID")
    void debeRetornarTrue_CuandoEmailPerteneceAOtroId(){
        when(personaJpaRepositorio.existsByEmailAndIdNot(EMAIL, ID_EXISTENTE)).thenReturn(true);

        boolean resultado = personaRepositorioAdaptador.existeEmailParaOtroId(EMAIL, ID_EXISTENTE);

        assertTrue(resultado);

        verify(logginRepositoryPuerto).info(MensajesLogInfra.CONFIRMANDO_EMAIL, EMAIL);
        verify(personaJpaRepositorio).existsByEmailAndIdNot(EMAIL, ID_EXISTENTE);

    }

    @SuppressWarnings("null")
    @Test
    @DisplayName("Debe de guardar persona, cuando se cree")
    void debeGuardarPersona_CuandoSeCree (){
        Persona persona = unaPersona().build();
        PersonaEntidad entidad = unaPersona().buildEntidad();
        PersonaEntidad entidadGuardada = unaPersona().conId(ID_EXISTENTE).buildEntidad();
        Persona personaGuardada = unaPersona().conId(ID_EXISTENTE).build();

        when(personaEntidadMapeador.convertirAEntidad(persona)).thenReturn(entidad);
        when(personaJpaRepositorio.save(entidad)).thenReturn(entidadGuardada);
        when(personaEntidadMapeador.convertirADTO(entidadGuardada)).thenReturn(personaGuardada);

        Persona resultado = personaRepositorioAdaptador.guardar(persona);

        compararResultados(personaGuardada, resultado);

        verify(logginRepositoryPuerto).info(MensajesLogInfra.PERSISTENCIA_PERSONA, persona.toString());
        verify(personaEntidadMapeador).convertirAEntidad(persona);
        verify(personaJpaRepositorio).save(entidad);
        verify(personaEntidadMapeador).convertirADTO(entidadGuardada);
    }

    @Test
    @DisplayName("Debe de eliminar persona")
    void debeEliminarPersona(){
        personaRepositorioAdaptador.eliminar(ID_EXISTENTE);

        verify(logginRepositoryPuerto).info(MensajesLogInfra.ELIMINAR_PERSONA, ID_EXISTENTE);
        verify(personaJpaRepositorio).deleteById(ID_EXISTENTE);
    }

    @SuppressWarnings({"null","unchecked"})
    @Test
    @DisplayName("Debe de retornar Busqueda Avanzada Cuando se busque por parametro")
    void debeRetornarBusquedaAvanzada_CuandoSeSolicite (){
        PersonaBusquedaAvanzada busqueda = unaPersonaBusquedaAvanzada().build();
        PersonaEntidad entidad = unaPersona().buildEntidad();
        Persona persona = unaPersona().build();
        Pageable pageable = PageRequest.of(0, 10);
        Page<PersonaEntidad> paginaEntidad = new PageImpl<>(List.of(entidad), pageable, 1);

        when(personaJpaRepositorio.findAll(any(Specification.class), eq(pageable))).thenReturn(paginaEntidad);
        when(personaEntidadMapeador.convertirADTO(entidad)).thenReturn(persona);

        Page<Persona> resultado = personaRepositorioAdaptador.busquedaAvanzada(busqueda, pageable);

        assertEquals(1, resultado.getTotalElements());
        verify(logginRepositoryPuerto).info(MensajesLogInfra.BUSQUEDA);

        verify(personaJpaRepositorio).findAll(any(Specification.class), eq(pageable));

        verify(personaEntidadMapeador).convertirADTO(entidad);
    }
}
