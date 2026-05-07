package co.com.ceiba.adnceiba.service;

import java.time.LocalDate;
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

@ExtendWith(MockitoExtension.class)
class PersonaServiceTest {

    @Mock
    private PersonaRepository personaRepository;
    //se le agrego
    @Mock
    private PersonaMapeador personaMapeador;

    @InjectMocks
    private PersonaService personaService;

    @Test
    @DisplayName("Debe retornar PersonaDTO cuando el ID existe en la BD")
    void debeRetornarPersonaDTO_cuandoIdExiste() {
        // Arrange
        Long idBuscado = 1L;
        Persona personaEnBD = unaPersona().conId(idBuscado).conNombre("Juan").build();
        when(personaRepository.findById(idBuscado)).thenReturn(Optional.of(personaEnBD));
        //se le agrego
        PersonaDTO dtoEsperado = unaPersona().conId(idBuscado).conNombre("Juan").buildDTO();
        when(personaMapeador.convertirADTO(personaEnBD)).thenReturn(dtoEsperado);

        // Act
        PersonaDTO resultado = personaService.buscarPersonaPorId(idBuscado);

        // Assert
        assertEquals(idBuscado, resultado.getId());
        assertEquals("Juan", resultado.getNombre());
        assertEquals("García", resultado.getApellido());
        assertEquals("juan.garcia@ceiba.com.co", resultado.getEmail());
        assertEquals(LocalDate.of(2000,01,15), resultado.getFechaNacimiento());
    }

    @Test
    @DisplayName("Debe lanzar DataNotFoundException cuando el ID no existe")
    void debeLanzarExcepcion_cuandoIdNoExiste() {
        // Arrange
        Long idInexistente = 999L;
        when(personaRepository.findById(idInexistente)).thenReturn(Optional.empty());

        // Act & Assert
        DataNotFoundException exception = assertThrows(
            DataNotFoundException.class,
            () -> personaService.buscarPersonaPorId(idInexistente)
        );

        assertEquals("Persona no encontrada con el ID ingresado: " + idInexistente, exception.getMessage());
    }

    @SuppressWarnings("null")
    @Test
    @DisplayName("Debe de crear Persona, guardar en la base de datos y retornar PersonaDTO")
    void debeCrearPersona_cuandoDatosSonValidos (){

        PersonaDTO dtoEntrada = unaPersona().buildDTO();
        Persona personaConvertirAEntidad = unaPersona().build();
        when(personaMapeador.convertirAEntidad(any())).thenReturn(personaConvertirAEntidad);
        
        Persona crearPersona = unaPersona().build();
        when(personaRepository.save(any())).thenReturn(crearPersona);

        PersonaDTO personaConvertirADTO = unaPersona().buildDTO();
        when(personaMapeador.convertirADTO(any())).thenReturn(personaConvertirADTO);

        PersonaDTO resultado = personaService.crearPersona(dtoEntrada);

        assertNotNull(dtoEntrada);
        assertEquals("Juan", resultado.getNombre());
        assertEquals("García", resultado.getApellido());
        assertEquals("juan.garcia@ceiba.com.co", resultado.getEmail());
        assertEquals(LocalDate.of(2000,01,15), resultado.getFechaNacimiento());
    }

    @SuppressWarnings("null")
    @Test
    @DisplayName("Debe de listar personas")
    void debeRetornarPersonaDTO_cuandoLlameListarPersonas(){

        List<Persona> listaPersona = List.of(unaPersona().build(), unaPersona().conNombre("Juan").build());
        when(personaRepository.findAll(any(Sort.class))).thenReturn(listaPersona);

        PersonaDTO listaDTO = unaPersona().buildDTO();
        when(personaMapeador.convertirADTO(any())).thenReturn(listaDTO);

        List<PersonaDTO> resultado = personaService.listarPersonas();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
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

        long idActualizado = 1L;
        PersonaDTO dtoEntrada = unaPersona().conId(idActualizado).buildDTO();
        Persona buscarPersonaBD = unaPersona().conId(idActualizado).conEmail("juan.garcia@ceiba.com.co").build();
        when(personaRepository.findById(idActualizado)).thenReturn(Optional.of(buscarPersonaBD));
        when(personaRepository.existsByEmailAndIdNot(any(), any())).thenReturn(false);

        PersonaDTO dtoRetornado = unaPersona().conId(idActualizado).conEmail("juan.garcia@ceiba.com.co").buildDTO();
        when(personaRepository.save(any())).thenReturn(buscarPersonaBD);
        when(personaMapeador.convertirADTO(buscarPersonaBD)).thenReturn(dtoRetornado);

        PersonaDTO resultado = personaService.actualizarPersona(idActualizado, dtoEntrada);

        assertEquals("Juan",resultado.getNombre());
        assertEquals("García",resultado.getApellido());
        assertEquals("juan.garcia@ceiba.com.co",resultado.getEmail());
        assertEquals(LocalDate.of(2000,01,15),resultado.getFechaNacimiento());
    }

    @Test
    @DisplayName("Debe lanzar DataNotFoundException cuando el ID no existe")
    void debeLanzarExcepcion_cuandoIdNoExisteEnBD() {
        // Arrange
        Long idInexistente = 999L;
        when(personaRepository.findById(idInexistente)).thenReturn(Optional.empty());

        // Act & Assert
        DataNotFoundException exception = assertThrows(
            DataNotFoundException.class,
            () -> personaService.actualizarPersona(idInexistente, unaPersona().buildDTO())
        );

        assertEquals("Persona no encontrada con el ID ingresado: " + idInexistente, exception.getMessage());
    }

    @Test
    @DisplayName("Debe lanzar DataNotFoundException cuando el Gmail lo tiene otra persona con difrente ID")
    void debeLanzarExcepcion_cuandoGmailEstaDuplicado(){

        long idActualizado = 1L;
        String emailActualizado = "juan.garcia@ceiba.com.co";

        PersonaDTO dtoEntrada = unaPersona().conId(idActualizado).conEmail(emailActualizado).buildDTO();
        Persona buscarPersonaBD = unaPersona().conId(idActualizado).conEmail(emailActualizado).build();
        when(personaRepository.findById(idActualizado)).thenReturn(Optional.of(buscarPersonaBD));
        when(personaRepository.existsByEmailAndIdNot(any(), any())).thenReturn(true);

        EmailException Exception = assertThrows(
            EmailException.class,
            () -> personaService.actualizarPersona(idActualizado, dtoEntrada)
        );
        assertEquals("El Email ya esta en uso", Exception.getMessage());
    }

    @Test
    @DisplayName("Debe eliminar Persona si esta existe")
    void debeEliminarPersona_cuadoPersonaExiste(){

        Long idEliminado = 1L;

        Persona eliminarPersona = unaPersona().conId(idEliminado).build();
        when(personaRepository.findById(idEliminado)).thenReturn(Optional.of(eliminarPersona));

        personaService.eliminarPersona(idEliminado);

        verify(personaRepository).deleteById(idEliminado);
    }

    @Test
    @DisplayName("Debe lanzar DataNotFoundException cuando el ID no existe")
    void debeLanzarExcepcion_cuandoIdNoExisteParaEliminar() {
        // Arrange
        Long idInexistente = 999L;
        when(personaRepository.findById(idInexistente)).thenReturn(Optional.empty());

        // Act & Assert
        DataNotFoundException exception = assertThrows(
            DataNotFoundException.class,
            () -> personaService.eliminarPersona(idInexistente)
        );
        assertEquals("Persona no encontrada con el ID ingresado: " + idInexistente, exception.getMessage());
    }
}