package co.com.ceiba.adnceiba.infrastructure.adapter.in.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import co.com.ceiba.adnceiba.domain.model.Persona;
//import co.com.ceiba.adnceiba.infrastructure.adapter.in.rest.PersonaDTO;
//import co.com.ceiba.adnceiba.infrastructure.adapter.in.rest.PersonaRestMapeador;
import static co.com.ceiba.adnceiba.testdatabuilder.PersonaTestDataBuilder.unaPersona;

class MapeadorPersonaADTOTest {

    private PersonaRestMapeador personaMapeador;

    @SuppressWarnings("unused")
    @BeforeEach
    void setUp() {
        personaMapeador = new PersonaRestMapeador();
    }

    @Test
    @DisplayName("Debe convertir Entidad a DTO con todos los campos correctos")
    void debeRetornarDTO_cuandoEntidadTieneTodosLosCampos() {
        Persona personaEsperada = unaPersona().conId(5L).conNombre("Ana").build();

        PersonaDTO personaActualizadaDTO = personaMapeador.convertirADTO(personaEsperada);

        assertEquals(personaEsperada.getId(), personaActualizadaDTO.getId());
        assertEquals(personaEsperada.getNombre(), personaActualizadaDTO.getNombre());
        assertEquals(personaEsperada.getApellido(), personaActualizadaDTO.getApellido());
        assertEquals(personaEsperada.getEmail(), personaActualizadaDTO.getEmail());
    }

    @Test
    @DisplayName("Debe convertir DTO a Entidad sin ID (para creación)")
    void debeRetornarEntidadSinId_cuandoConvierteDTOParaCreacion() {
        PersonaDTO dto = unaPersona().buildDTO();

        Persona resultado = personaMapeador.convertirAEntidad(dto);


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

        assertEquals(resultado.getId(), resultadoActualizar.getId());
        assertEquals(resultado.getNombre(), resultadoActualizar.getNombre());
        assertEquals(resultado.getApellido(), resultadoActualizar.getApellido());
        assertEquals(resultado.getEmail(), resultadoActualizar.getEmail());
        assertEquals(resultado.getFechaNacimiento(), resultadoActualizar.getFechaNacimiento());
    }
}