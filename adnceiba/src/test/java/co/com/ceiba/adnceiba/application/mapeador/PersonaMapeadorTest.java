package co.com.ceiba.adnceiba.application.mapeador;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import co.com.ceiba.adnceiba.domain.model.Persona;
import static co.com.ceiba.adnceiba.testdatabuilder.PersonaTestDataBuilder.unaPersona;

public class PersonaMapeadorTest {

    private PersonaMapeador personaMapeadorActualizar;

    @SuppressWarnings("unused")
    @BeforeEach
    void actualizar() {
        personaMapeadorActualizar = new PersonaMapeador();
    }

    @Test
    @DisplayName("Debe de retornar DTO al momento de actualizar Persona")
    void debeRetornarDatosActualizados_cuandoActualicePersona (){
        Persona resultado = unaPersona().conId(5L).conNombre("Juan"). build();
        Persona resultadoActualizar = unaPersona().conId(5L).conNombre("Ana").conEmail("maria@ceiba.com").build();

        personaMapeadorActualizar.actualizarEntidadDesdeDTO(resultado, resultadoActualizar);

        assertEquals(resultado.getId(), resultadoActualizar.getId());
        assertEquals(resultado.getNombre(), resultadoActualizar.getNombre());
        assertEquals(resultado.getApellido(), resultadoActualizar.getApellido());
        assertEquals(resultado.getEmail(), resultadoActualizar.getEmail());
        assertEquals(resultado.getFechaNacimiento(), resultadoActualizar.getFechaNacimiento());
    }
    
}
