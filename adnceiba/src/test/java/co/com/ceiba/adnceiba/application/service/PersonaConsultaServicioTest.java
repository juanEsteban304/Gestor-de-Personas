package co.com.ceiba.adnceiba.application.service;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import co.com.ceiba.adnceiba.domain.exception.DataNotFoundException;
import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto;
import co.com.ceiba.adnceiba.domain.utilidades.MensajesLogDominio;
import static co.com.ceiba.adnceiba.testdatabuilder.PersonaTestDataBuilder.unaPersona;

@ExtendWith(MockitoExtension.class)
class PersonaConsultaServicioTest {

    @Mock
    private PersonaRepositorioConsultaPuerto repositorioConsulta;
    @Mock
    private LogginRepositoryPuerto logginRepositoryPuerto;
    
    @InjectMocks
    private PersonaConsultaServicio personaConsultaServicio;

    private static final long ID_INEXISTENTE = 999L;
    private static final long ID_EXISTENTE = 1L;

    private void cuandoElIdNoExisteBD() {
        when(repositorioConsulta.buscarPorId(ID_INEXISTENTE)).thenReturn(Optional.empty());
    }

    private void debeContenerMensajePersonaNoEncontrada (DataNotFoundException ex){
    assertEquals("Persona no encontrada con el ID ingresado: " + ID_INEXISTENTE, ex.getMessage());
    }

    private Persona buscarIdEnBD() {
        Persona personaEnBD = unaPersona().conId(ID_EXISTENTE).build();
        when(repositorioConsulta.buscarPorId(ID_EXISTENTE)).thenReturn(Optional.of(personaEnBD));
        return personaEnBD;
    }
    
    private void compararResultados(Persona esperado, Persona resultado){
        assertEquals(ID_EXISTENTE, resultado.getId());
        assertEquals(esperado.getNombre(), resultado.getNombre());
        assertEquals(esperado.getApellido(), resultado.getApellido());
        assertEquals(esperado.getEmail(), resultado.getEmail());
        assertEquals(esperado.getFechaNacimiento(), resultado.getFechaNacimiento());
    }
    
    @Test
    @DisplayName("Debe retornar Persona cuando el ID existe en la BD")
    void debeRetornarPersonaDTO_cuandoIdExiste() {
        Persona personaEsperada = buscarIdEnBD();
        
        Persona resultado = personaConsultaServicio.buscarPersonaPorId(ID_EXISTENTE);

        verify(logginRepositoryPuerto).info(MensajesLogDominio.BUSCANDO_PERSONA_ID, ID_EXISTENTE);
        compararResultados(personaEsperada, resultado);
    }

    @Test
    @DisplayName("Debe lanzar DataNotFoundException cuando el ID no existe")
    void debeLanzarExcepcion_cuandoIdNoExiste() {
        cuandoElIdNoExisteBD();
        DataNotFoundException exception = assertThrows(
            DataNotFoundException.class,
            () -> personaConsultaServicio.buscarPersonaPorId(ID_INEXISTENTE)
        );
       debeContenerMensajePersonaNoEncontrada(exception);
    }

    @Test
    @DisplayName("Debe de listar personas")
    void debeRetornarListarPersona_cuandoLlameListarPersonas(){
        List<Persona> listaPersona = List.of(unaPersona().build(), unaPersona().build());
        when(repositorioConsulta.listarOrdenadosPorApellido()).thenReturn(listaPersona);

        List<Persona> resultado = personaConsultaServicio.listarPersonas();

        assertNotNull(resultado);
        assertEquals(listaPersona.size(), resultado.size());
        verify(logginRepositoryPuerto).info(MensajesLogDominio.SERVICIO_LISTAR_PERSONA);
        verify(repositorioConsulta).listarOrdenadosPorApellido();
    }

    @Test
    @DisplayName("Debe de retornar una lista vacia")
    void debeRetornarListarPersonaVacio_cuandoNoRetornaNada(){
        List<Persona> listaPersona = List.of();
        when(repositorioConsulta.listarOrdenadosPorApellido()).thenReturn(listaPersona);

        List<Persona> resultado = personaConsultaServicio.listarPersonas();

        assertTrue(resultado.isEmpty());
        verify(logginRepositoryPuerto).info(MensajesLogDominio.SERVICIO_LISTAR_PERSONA);
        verify(repositorioConsulta).listarOrdenadosPorApellido();
    }
}
