package co.com.ceiba.adnceiba.application.service;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import co.com.ceiba.adnceiba.domain.exception.DataNotFoundException;
import co.com.ceiba.adnceiba.domain.exception.EmailException;
import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto;
import static co.com.ceiba.adnceiba.testdatabuilder.PersonaTestDataBuilder.unaPersona;

@ExtendWith(MockitoExtension.class)
class PersonaComandoServicioTest {

    @Mock
    private PersonaRepositorioConsultaPuerto repositorioConsulta;
    @Mock
    private PersonaValidador personaValidador;
    @Mock
    private PersonaRepositorioComandoPuerto repositorioComando;
    @InjectMocks
    private PersonaComandoServicio personaComandoServicio;

    private static final long ID_INEXISTENTE = 999L;
    private static final long ID_EXISTENTE = 1L;
    private static final String GMAIL = "juan.garcia@ceiba.com.co";
    private static final String MENSAJE_EMAIL_DUPLICADO = "El Email ya esta en uso";
    
    private Persona persona(){
        return unaPersona().build();
    }

    private void cuandoElIdNoExisteBD() {
        when(repositorioConsulta.buscarPorId(ID_INEXISTENTE)).thenReturn(Optional.empty());
    }

    private void debeContenerMensajePersonaNoEncontrada (DataNotFoundException ex){
    assertEquals("Persona no encontrada con el ID ingresado: " + ID_INEXISTENTE, ex.getMessage());
    }
    
    private void compararResultados(Persona esperado, Persona resultado){
        assertEquals(ID_EXISTENTE, resultado.getId());
        assertEquals(esperado.getNombre(), resultado.getNombre());
        assertEquals(esperado.getApellido(), resultado.getApellido());
        assertEquals(esperado.getEmail(), resultado.getEmail());
        assertEquals(esperado.getFechaNacimiento(), resultado.getFechaNacimiento());
    }

    @Test
    @DisplayName("Debe crear una persona, guardarla en la BD y retornarla")
    void debeCrearPersona_cuandoDatosSonValidos (){
        Persona persona = persona();
        
        doNothing().when(personaValidador).validarEmailUnico(anyString(), anyLong());
        when(repositorioComando.guardar(any(Persona.class))).thenReturn(persona);
        
        Persona resultado = personaComandoServicio.crearPersona(persona);

        compararResultados(persona, resultado);
        verify(repositorioComando).guardar(any(Persona.class));
        verify(personaValidador).validarEmailUnico(anyString(), anyLong());
    }

    @Test
    @DisplayName("Debe de actualizar persona y validar si el gmail existe en algun otro usuario")
    void debeActualizarPersona_cuandoValideEmailInexistente(){
        Persona buscarPersonaBD = unaPersona().conId(ID_EXISTENTE).conEmail("juan.garcia@ceiba.com.co").build();
        when(repositorioConsulta.buscarPorId(ID_EXISTENTE)).thenReturn(Optional.of(buscarPersonaBD));
        when(repositorioConsulta.existeEmailParaOtroId(anyString(), anyLong())).thenReturn(false);

        when(repositorioComando.guardar(any(Persona.class))).thenReturn(buscarPersonaBD);
        
        Persona resultado = personaComandoServicio.actualizarPersona(ID_EXISTENTE, buscarPersonaBD);

        assertEquals(buscarPersonaBD.getNombre(),resultado.getNombre());
        assertEquals(buscarPersonaBD.getApellido(),resultado.getApellido());
        assertEquals(buscarPersonaBD.getEmail(),resultado.getEmail());
        assertEquals(buscarPersonaBD.getFechaNacimiento(),resultado.getFechaNacimiento());

        verify(repositorioConsulta).buscarPorId(ID_EXISTENTE);
        verify(repositorioConsulta).existeEmailParaOtroId(anyString(), anyLong());
        verify(repositorioComando).guardar(any(Persona.class));
    }

     @Test
    @DisplayName("Debe lanzar DataNotFoundException cuando el ID no existe para actualizar")
    void debeLanzarExcepcion_cuandoIdNoExisteEnBDParaActualizar() {
       cuandoElIdNoExisteBD();
        DataNotFoundException exception = assertThrows(
            DataNotFoundException.class,
            () -> personaComandoServicio.actualizarPersona(ID_INEXISTENTE, unaPersona().build())
        );
        debeContenerMensajePersonaNoEncontrada(exception);
        
    }

    @Test
    @DisplayName("Debe lanzar DataNotFoundException cuando el Gmail lo tiene otra persona con difrente ID")
    void debeLanzarExcepcion_cuandoGmailEstaDuplicado(){

        Persona buscarPersonaBD = unaPersona().conId(ID_EXISTENTE).conEmail(GMAIL).build();
        when(repositorioConsulta.buscarPorId(ID_EXISTENTE)).thenReturn(Optional.of(buscarPersonaBD));
        when(repositorioConsulta.existeEmailParaOtroId(GMAIL, ID_EXISTENTE)).thenReturn(true);
        
        EmailException Exception = assertThrows(
            EmailException.class,
            () -> personaComandoServicio.actualizarPersona(ID_EXISTENTE, buscarPersonaBD)
        );
        assertEquals(MENSAJE_EMAIL_DUPLICADO, Exception.getMessage());
    }

    @Test
    @DisplayName("Debe eliminar Persona si esta existe")
    void debeEliminarPersona_cuadoPersonaExiste(){
        Persona eliminarPersona = unaPersona().conId(ID_EXISTENTE).build();
        when(repositorioConsulta.buscarPorId(ID_EXISTENTE)).thenReturn(Optional.of(eliminarPersona));

        personaComandoServicio.eliminarPersona(ID_EXISTENTE);
        verify(repositorioComando).eliminar(ID_EXISTENTE);
    }
    
    @Test
    @DisplayName("Debe lanzar DataNotFoundException cuando el ID no existe")
    void debeLanzarExcepcion_cuandoIdNoExisteParaEliminar() {
        cuandoElIdNoExisteBD();
        DataNotFoundException exception = assertThrows(
            DataNotFoundException.class,
            () -> personaComandoServicio.eliminarPersona(ID_INEXISTENTE)
        );
        debeContenerMensajePersonaNoEncontrada(exception);
    }
}
