package co.com.ceiba.adnceiba.service;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;

import co.com.ceiba.adnceiba.domain.Persona;
import co.com.ceiba.adnceiba.dto.PersonaDTO;
import co.com.ceiba.adnceiba.exception.DataNotFoundException;
import co.com.ceiba.adnceiba.exception.EmailException;
import co.com.ceiba.adnceiba.mapeador.PersonaMapeador;
import co.com.ceiba.adnceiba.repository.PersonaRepository;
import static co.com.ceiba.adnceiba.testdatabuilder.PersonaTestDataBuilder.unaPersona;
import co.com.ceiba.adnceiba.validador.PersonaValidador;

@ExtendWith(MockitoExtension.class)
class PersonaServiceTest {

    @Mock
    private PersonaRepository personaRepository;
    @Mock
    private PersonaMapeador personaMapeador;
    @Mock
    private PersonaValidador personaValidador;
    @InjectMocks
    private PersonaService personaService;

    private static final long ID_INEXISTENTE = 999L;
    private static final long ID_EXISTENTE = 1L;
    private static final String GMAIL = "juan.garcia@ceiba.com.co";
    private static final String MENSAJE_EMAIL_DUPLICADO = "El Email ya esta en uso";

    private PersonaDTO dtoPersona(){
        return unaPersona().buildDTO();
    }
    
    private Persona persona(){
        return unaPersona().build();
    }

    private void cuandoElIdNoExisteBD() {
        when(personaRepository.findById(ID_INEXISTENTE)).thenReturn(Optional.empty());
    }

    private void debeContenerMensajePersonaNoEncontrada (DataNotFoundException ex){
    assertEquals("Persona no encontrada con el ID ingresado: " + ID_INEXISTENTE, ex.getMessage());
    }

    private PersonaDTO buscarIdEnBD(){
        Persona personaEnBD = unaPersona().conId(ID_EXISTENTE).build();
        when(personaRepository.findById(ID_EXISTENTE)).thenReturn(Optional.of(personaEnBD));

        PersonaDTO dtoEsperado = unaPersona().conId(ID_EXISTENTE).buildDTO();
        when(personaMapeador.convertirADTO(personaEnBD)).thenReturn(dtoEsperado);

        return dtoEsperado;
    } 
    
    private void compararResultados(PersonaDTO esperado, PersonaDTO resultado){
        assertEquals(ID_EXISTENTE, resultado.getId());
        assertEquals(esperado.getNombre(), resultado.getNombre());
        assertEquals(esperado.getApellido(), resultado.getApellido());
        assertEquals(esperado.getEmail(), resultado.getEmail());
        assertEquals(esperado.getFechaNacimiento(), resultado.getFechaNacimiento());
    }
    
    @Test
    @DisplayName("Debe retornar PersonaDTO cuando el ID existe en la BD")
    void debeRetornarPersonaDTO_cuandoIdExiste() {
        PersonaDTO dtoEsperado =buscarIdEnBD();
        
        PersonaDTO resultado = personaService.buscarPersonaPorId(ID_EXISTENTE);

        compararResultados(dtoEsperado, resultado);
    }

    @Test
    @DisplayName("Debe lanzar DataNotFoundException cuando el ID no existe")
    void debeLanzarExcepcion_cuandoIdNoExiste() {
        cuandoElIdNoExisteBD();
        DataNotFoundException exception = assertThrows(
            DataNotFoundException.class,
            () -> personaService.buscarPersonaPorId(ID_INEXISTENTE)
        );
       debeContenerMensajePersonaNoEncontrada(exception);
    }
    
    @SuppressWarnings("null")
    @Test
    @DisplayName("Debe de crear Persona, guardar en la base de datos y retornar PersonaDTO")
    void debeCrearPersona_cuandoDatosSonValidos (){
        PersonaDTO dtoEntrada = dtoPersona();
        Persona personaConvertirAEntidad = persona();
        when(personaMapeador.convertirAEntidad(dtoEntrada)).thenReturn(personaConvertirAEntidad);
        
        when(personaRepository.save(any(Persona.class))).thenReturn(personaConvertirAEntidad);

        when(personaMapeador.convertirADTO(personaConvertirAEntidad)).thenReturn(dtoEntrada);

        PersonaDTO resultado = personaService.crearPersona(dtoEntrada);

        compararResultados(dtoEntrada, resultado);
    }
    
    @SuppressWarnings("null")
    @Test
    @DisplayName("Debe de listar personas")
    void debeRetornarPersonaDTO_cuandoLlameListarPersonas(){
        List<Persona> listaPersona = List.of(unaPersona().build(), unaPersona().build());
        when(personaRepository.findAll(any(Sort.class))).thenReturn(listaPersona);

        PersonaDTO listaDTO = dtoPersona();
        when(personaMapeador.convertirADTO(any(Persona.class))).thenReturn(listaDTO);

        List<PersonaDTO> resultado = personaService.listarPersonas();

        assertNotNull(resultado);
        assertEquals(listaPersona.size(), resultado.size());
    }
    
    @SuppressWarnings("null")
    @Test
    @DisplayName("Debe de retornar una lista vacia")
    void debeRetornarPersonaDTOVacio_cuandoNoRetornaNada(){
        List<Persona> listaPersona = List.of();
        when(personaRepository.findAll(any(Sort.class))).thenReturn(listaPersona);

        List<PersonaDTO> resultado = personaService.listarPersonas();

        assertTrue(resultado.isEmpty());
    }
    
    @SuppressWarnings("null")
    @Test
    @DisplayName("Debe de actualizar persona y validar si el gmail existe en algun otro usuario")
    void debeActualizarPersona_cuandoValideEmailInexistente(){
        PersonaDTO dtoEntrada = unaPersona().conId(ID_EXISTENTE).buildDTO();
        Persona buscarPersonaBD = unaPersona().conId(ID_EXISTENTE).conEmail("juan.garcia@ceiba.com.co").build();
        when(personaRepository.findById(ID_EXISTENTE)).thenReturn(Optional.of(buscarPersonaBD));
        doNothing().when(personaValidador).validarEmailUnico(any(), any());

        when(personaRepository.save(any(Persona.class))).thenReturn(buscarPersonaBD);
        when(personaMapeador.convertirADTO(buscarPersonaBD)).thenReturn(dtoEntrada);

        PersonaDTO resultado = personaService.actualizarPersona(ID_EXISTENTE, dtoEntrada);

        assertEquals(dtoEntrada.getNombre(),resultado.getNombre());
        assertEquals(dtoEntrada.getApellido(),resultado.getApellido());
        assertEquals(dtoEntrada.getEmail(),resultado.getEmail());
        assertEquals(dtoEntrada.getFechaNacimiento(),resultado.getFechaNacimiento());
    }
    
    @Test
    @DisplayName("Debe lanzar DataNotFoundException cuando el ID no existe")
    void debeLanzarExcepcion_cuandoIdNoExisteEnBD() {
       cuandoElIdNoExisteBD();
        DataNotFoundException exception = assertThrows(
            DataNotFoundException.class,
            () -> personaService.actualizarPersona(ID_INEXISTENTE, unaPersona().buildDTO())
        );
        debeContenerMensajePersonaNoEncontrada(exception);
    }

    @Test
    @DisplayName("Debe lanzar DataNotFoundException cuando el Gmail lo tiene otra persona con difrente ID")
    void debeLanzarExcepcion_cuandoGmailEstaDuplicado(){

        PersonaDTO dtoEntrada = unaPersona().conId(ID_EXISTENTE).conEmail(GMAIL).buildDTO();
        Persona buscarPersonaBD = unaPersona().conId(ID_EXISTENTE).conEmail(GMAIL).build();
        when(personaRepository.findById(ID_EXISTENTE)).thenReturn(Optional.of(buscarPersonaBD));
        doThrow(new EmailException(MENSAJE_EMAIL_DUPLICADO)).when(personaValidador).validarEmailUnico(any(), any());

        EmailException Exception = assertThrows(
            EmailException.class,
            () -> personaService.actualizarPersona(ID_EXISTENTE, dtoEntrada)
        );
        assertEquals("El Email ya esta en uso", Exception.getMessage());
    }
    
    @Test
    @DisplayName("Debe eliminar Persona si esta existe")
    void debeEliminarPersona_cuadoPersonaExiste(){
        Persona eliminarPersona = unaPersona().conId(ID_EXISTENTE).build();
        when(personaRepository.findById(ID_EXISTENTE)).thenReturn(Optional.of(eliminarPersona));

        personaService.eliminarPersona(ID_EXISTENTE);
        verify(personaRepository).deleteById(ID_EXISTENTE);
    }
    
    @Test
    @DisplayName("Debe lanzar DataNotFoundException cuando el ID no existe")
    void debeLanzarExcepcion_cuandoIdNoExisteParaEliminar() {
        cuandoElIdNoExisteBD();
        DataNotFoundException exception = assertThrows(
            DataNotFoundException.class,
            () -> personaService.eliminarPersona(ID_INEXISTENTE)
        );
        debeContenerMensajePersonaNoEncontrada(exception);
    }
}