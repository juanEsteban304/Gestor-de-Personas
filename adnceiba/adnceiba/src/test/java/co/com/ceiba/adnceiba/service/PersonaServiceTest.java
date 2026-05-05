package co.com.ceiba.adnceiba.service;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import co.com.ceiba.adnceiba.domain.Persona;
import co.com.ceiba.adnceiba.dto.PersonaDTO;
import co.com.ceiba.adnceiba.exception.DataNotFoundException;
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
}