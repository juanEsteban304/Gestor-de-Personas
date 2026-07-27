package co.com.ceiba.adnceiba.application.mapeador;

import static co.com.ceiba.adnceiba.testdatabuilder.PersonaBusquedaAvanzadaTestDataBuilder.unaPersonaBusquedaAvanzada;
import static co.com.ceiba.adnceiba.testdatabuilder.PersonaTestDataBuilder.unaPersona;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

import java.time.LocalDate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.model.PersonaBusquedaAvanzada;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.domain.utilidades.MensajesLogDominio;

@ExtendWith(MockitoExtension.class)
public class PersonaMapeadorTest {

    @Mock
    private LogginRepositoryPuerto logginRepositoryPuerto;
    @InjectMocks
    private PersonaMapeador personaMapeador;

    @Test
    @DisplayName("debeActualizarTodosLosDatos_CuandoSeActualizaUnaPersona")
    void debeActualizarDatos_CuandoSeActualizaPersona(){
        Persona personaexistente = unaPersona().build();
        Persona personaActualizada = unaPersona().conNombre("Jesus")
                                                 .conApellido("Fajardo")
                                                 .conEmail("jesus.fajardo@gmail.com")
                                                 .conFechaNacimiento(LocalDate.of(2004, 07, 22))
                                                 .build();
        personaMapeador.actualizarEntidadDesdeDTO(personaexistente, personaActualizada);

        assertEquals(personaexistente.getNombre(), personaActualizada.getNombre());
        assertEquals(personaexistente.getApellido(), personaActualizada.getApellido());
        assertEquals(personaexistente.getEmail(), personaActualizada.getEmail());
        assertEquals(personaexistente.getFechaNacimiento(), personaActualizada.getFechaNacimiento());
        verify(logginRepositoryPuerto).info(eq(MensajesLogDominio.ACTUALIZANDO_PERSONA_ENTIDAD),eq(personaActualizada.toString()));
    }
    
    @Test
    @DisplayName("Debe mapear correctamente los datos de búsqueda avanzada")
    void debeMapearPersonaBusquedaAvanzada_CuandoSeRecibenTodosLosDatos() {

        PersonaBusquedaAvanzada personaBusqueda = unaPersonaBusquedaAvanzada().build();
        PersonaBusquedaAvanzada resultado = personaMapeador.mapearPersonaBusquedaAvanzada(personaBusqueda.getNombre()
                                                                                          ,personaBusqueda.getApellido()
                                                                                          ,personaBusqueda.getFechaInicio()
                                                                                          ,personaBusqueda.getFechaFinal());

        assertEquals(personaBusqueda.getNombre(), resultado.getNombre());
        assertEquals(personaBusqueda.getApellido(), resultado.getApellido());
        assertEquals(personaBusqueda.getFechaInicio(), resultado.getFechaInicio());
        assertEquals(personaBusqueda.getFechaFinal(), resultado.getFechaFinal());
    }
}
