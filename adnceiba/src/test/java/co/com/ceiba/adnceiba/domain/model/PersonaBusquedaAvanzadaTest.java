package co.com.ceiba.adnceiba.domain.model;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static co.com.ceiba.adnceiba.testdatabuilder.PersonaBusquedaAvanzadaTestDataBuilder.unaPersonaBusquedaAvanzada;

public class PersonaBusquedaAvanzadaTest {

    private static final String NOMBRE = "Juan";
    private static final String APELLIDO = "Garcia";
    private static final int EDAD = 20;
    private static final LocalDate FECHA_ACTUAL = LocalDate.now();
    private static final int ANO_NACIMIENTO = FECHA_ACTUAL.getYear() - EDAD;
    
    
    private LocalDate obtenerFechaInicio() {
    return LocalDate.of(ANO_NACIMIENTO - 1,FECHA_ACTUAL.getMonthValue(),FECHA_ACTUAL.getDayOfMonth());
    }

    private LocalDate obtenerFechaFinal() {
    return LocalDate.of(ANO_NACIMIENTO,FECHA_ACTUAL.getMonthValue(),FECHA_ACTUAL.getDayOfMonth());
}
    @Test
    @DisplayName("Debe modificar el nombre")
    void debeModificarNombre() {
        PersonaBusquedaAvanzada persona = unaPersonaBusquedaAvanzada().build();
        persona.setNombre(NOMBRE);
        assertEquals(NOMBRE, persona.getNombre());
    }

    @Test
    @DisplayName("Debe modificar el Apellido")
    void debeModificarApellido() {
        PersonaBusquedaAvanzada persona = unaPersonaBusquedaAvanzada().build();
        persona.setApellido(APELLIDO);
        assertEquals(APELLIDO, persona.getApellido());
    }

    @Test
    @DisplayName("Debe modificar la fecha inicial")
    void debeModificarFechaInicial() {
        PersonaBusquedaAvanzada persona = unaPersonaBusquedaAvanzada().build();
        LocalDate fecha = obtenerFechaInicio();
        persona.setFechaInicio(fecha);
        assertEquals(fecha, persona.getFechaInicio());
    }

    @Test
    @DisplayName("Debe modificar la fecha Final")
    void debeModificarFechaFinal() {
        PersonaBusquedaAvanzada persona = unaPersonaBusquedaAvanzada().build();
        LocalDate fecha = obtenerFechaFinal();
        persona.setFechaFinal(fecha);
        assertEquals(fecha, persona.getFechaFinal());
    }

    @Test
    @DisplayName("Debe retornar el toString correctamente")
    void debeRetornarToString() {
        PersonaBusquedaAvanzada persona = unaPersonaBusquedaAvanzada()
        .conNombre(NOMBRE)
        .conApellido(APELLIDO)
        .conFechaInicial(obtenerFechaInicio())
        .conFechaFinal(obtenerFechaFinal())
        .build();

        String esperado = 
            "PersonaBusquedaAvanzada{" +
            "nombre=" + NOMBRE +
            ", apellido=" + APELLIDO +
            ", fechaInicio=" + obtenerFechaInicio() +
            ", fechaFinal=" + obtenerFechaFinal() +
            "}";

        assertEquals(esperado, persona.toString());
    }
}
