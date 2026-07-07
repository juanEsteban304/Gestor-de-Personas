package co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;

import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import static co.com.ceiba.adnceiba.testdatabuilder.PersonaTestDataBuilder.unaPersona;

public class PersonaEntidadMapeadorTest {

    private PersonaEntidadMapeador personaEntidadMapeador;

    @SuppressWarnings("unused")
    private LogginRepositoryPuerto logginRepositoryPuerto;

    @SuppressWarnings("unused")
    @BeforeEach
    void setUp() {
        logginRepositoryPuerto = mock(LogginRepositoryPuerto.class);
        personaEntidadMapeador = new PersonaEntidadMapeador(logginRepositoryPuerto);
}

    private void comparar (Persona persona,PersonaEntidad personaEntidad){

        assertEquals(persona.getId(), personaEntidad.getId());
        assertEquals(persona.getNombre(), personaEntidad.getNombre());
        assertEquals(persona.getApellido(), personaEntidad.getApellido());
        assertEquals(persona.getEmail(), personaEntidad.getEmail());
        assertEquals(persona.getFechaNacimiento(), personaEntidad.getFechaNacimiento());
    }

    @Test
    @DisplayName("Dede convertir persona a entidad")
    void debeConvertirPersonaAEntidad(){
        Persona persona = unaPersona().build();
        PersonaEntidad resultado = personaEntidadMapeador.convertirAEntidad(persona);
        
        comparar(persona, resultado);
    }

    @Test
    @DisplayName("Debe contener entidad a persona")
    void debeConvertirEntidadAPersona(){
        PersonaEntidad entidad = unaPersona().buildEntidad();
        Persona resultado = personaEntidadMapeador.convertirADTO(entidad);

        comparar(resultado, entidad);
    }
    
}
