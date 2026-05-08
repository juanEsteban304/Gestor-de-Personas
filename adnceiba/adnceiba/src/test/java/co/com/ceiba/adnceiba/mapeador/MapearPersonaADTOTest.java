package co.com.ceiba.adnceiba.mapeador;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import co.com.ceiba.adnceiba.domain.Persona;
import co.com.ceiba.adnceiba.dto.PersonaDTO;
import static co.com.ceiba.adnceiba.testdatabuilder.PersonaTestDataBuilder.unaPersona;

class PersonaMapeadorTest {

    private PersonaMapeador personaMapeador;

    @SuppressWarnings("unused")
    @BeforeEach
    void setUp() {
        personaMapeador = new PersonaMapeador();
    }

    @Test
    @DisplayName("Debe convertir Entidad a DTO con todos los campos correctos")
    void debeRetornarDTO_cuandoEntidadTieneTodosLosCampos() {
        // Arrange
        Persona persona = unaPersona().conId(5L).conNombre("Ana").build();

        // Act
        PersonaDTO resultado = personaMapeador.convertirADTO(persona);

        // Assert
        assertEquals(5L, resultado.getId());
        assertEquals("Ana", resultado.getNombre());
        assertEquals("García", resultado.getApellido());
        assertEquals("juan.garcia@ceiba.com.co", resultado.getEmail());
    }

    @Test
    @DisplayName("Debe convertir DTO a Entidad sin ID (para creación)")
    void debeRetornarEntidadSinId_cuandoConvierteDTOParaCreacion() {
        // Arrange
        PersonaDTO dto = unaPersona().buildDTO();

        // Act
        Persona resultado = personaMapeador.convertirAEntidad(dto);

        // Assert
        assertNull(resultado.getId());
        assertEquals(dto.getNombre(), resultado.getNombre());
        assertEquals(dto.getApellido(), resultado.getApellido());
        assertEquals(dto.getEmail(), resultado.getEmail());
        assertEquals(dto.getFechaNacimiento(), resultado.getFechaNacimiento());
    }

    @Test
    @DisplayName("Debe de retornar DTO al momento de actualizar Persona")
    void debeRetornarDatosActualizados_cuandoActualicePersona(){
        Persona resultado = unaPersona().conId(5L).conNombre("Juan"). build();
        PersonaDTO resultadoActualizar = unaPersona().conId(5L).conNombre("Ana").conEmail("maria@ceiba.com").buildDTO();

        personaMapeador.actualizarEntidadDesdeDTO(resultado, resultadoActualizar);

        assertEquals(resultado.getNombre(), resultadoActualizar.getNombre());
        assertEquals(resultado.getApellido(), resultadoActualizar.getApellido());
        assertEquals(resultado.getEmail(), resultadoActualizar.getEmail());
        assertEquals(resultado.getFechaNacimiento(), resultadoActualizar.getFechaNacimiento());
    }
}