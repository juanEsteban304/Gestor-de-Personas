package co.com.ceiba.adnceiba.application.service;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import co.com.ceiba.adnceiba.application.mapeador.PersonaMapeador;
import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.model.PersonaBusquedaAvanzada;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto;
import static co.com.ceiba.adnceiba.testdatabuilder.PersonaBusquedaAvanzadaTestDataBuilder.unaPersonaBusquedaAvanzada;
import static co.com.ceiba.adnceiba.testdatabuilder.PersonaTestDataBuilder.unaPersona;

@ExtendWith(MockitoExtension.class)
public class PersonaBusquedaServicioTest {

        @Mock
        private PersonaRepositorioConsultaPuerto personaRepositorioConsultaPuerto;
        @Mock
        private PersonaMapeador personaMapeador;
        @InjectMocks
        private PersonaBusquedaServicio personaBusquedaServicio;

        private static final Integer EDAD = 20;

        @Test
        @DisplayName("Debe realizar la búsqueda avanzada cuando la edad es nula")
        void debeRealizarBusquedaAvanzada_CuandoEdadEsNula() {
                Pageable pageable = PageRequest.of(0, 2, Sort.by("apellido").ascending()) ;
                PersonaBusquedaAvanzada busqueda = unaPersonaBusquedaAvanzada().build() ;
                Persona persona = unaPersona().build();
                Page<Persona> paginaEsperada = new PageImpl<>(List.of(persona));

                when(personaMapeador.mapearPersonaBusquedaAvanzada(busqueda.getNombre(),busqueda.getApellido(),busqueda.getFechaInicio(),busqueda.getFechaFinal())).thenReturn(busqueda);
                when(personaRepositorioConsultaPuerto.busquedaAvanzada(busqueda, pageable)).thenReturn(paginaEsperada);

                Page<Persona> resultado = personaBusquedaServicio.busquedaAvanzada(busqueda.getNombre(),busqueda.getApellido(),null, 0,2,"apellido,asc");

                assertEquals(paginaEsperada, resultado);
                verify(personaMapeador).mapearPersonaBusquedaAvanzada(busqueda.getNombre(),busqueda.getApellido(),busqueda.getFechaInicio(),busqueda.getFechaFinal());
                verify(personaRepositorioConsultaPuerto).busquedaAvanzada(busqueda, pageable);
        }

        @Test
        @DisplayName("Debe realizar la búsqueda avanzada cuando envie la edad")
        void debeRealizarBusquedaAvanzada_CuandoRecibaEdad() {
                Pageable pageable = PageRequest.of(0, 2,Sort.by(Sort.Direction.ASC, "apellido"));
                Persona persona = unaPersona().build();
                LocalDate fechaActual = LocalDate.now();
                int anoNacimiento = fechaActual.getYear() - EDAD;
                LocalDate fechaInicial = LocalDate.of(anoNacimiento -1, fechaActual.getMonthValue(), fechaActual.getDayOfMonth());
                LocalDate fechaFinal = LocalDate.of(anoNacimiento, fechaActual.getMonthValue(), fechaActual.getDayOfMonth());
                PersonaBusquedaAvanzada personaBusquedaAvanzada = unaPersonaBusquedaAvanzada().conFechaInicial(fechaInicial).conFechaFinal(fechaFinal).build();
                Page<Persona> paginaEsperada = new PageImpl<>(List.of(persona));

                when(personaMapeador.mapearPersonaBusquedaAvanzada(personaBusquedaAvanzada.getNombre(), personaBusquedaAvanzada.getApellido(), fechaInicial, fechaFinal)).thenReturn(personaBusquedaAvanzada);
                when(personaRepositorioConsultaPuerto.busquedaAvanzada(personaBusquedaAvanzada, pageable)).thenReturn(paginaEsperada);

                Page<Persona> resultado = personaBusquedaServicio.busquedaAvanzada(personaBusquedaAvanzada.getNombre(),personaBusquedaAvanzada.getApellido(),EDAD,0,2,"apellido,asc");
                
                assertEquals(paginaEsperada, resultado);
                verify(personaMapeador).mapearPersonaBusquedaAvanzada(personaBusquedaAvanzada.getNombre(), personaBusquedaAvanzada.getApellido(), fechaInicial, fechaFinal);
                verify(personaRepositorioConsultaPuerto).busquedaAvanzada(personaBusquedaAvanzada, pageable);
        }
}
