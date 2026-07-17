package co.com.ceiba.adnceiba.testdatabuilder;

import java.time.LocalDate;

import co.com.ceiba.adnceiba.domain.model.PersonaBusquedaAvanzada;

public class PersonaBusquedaAvanzadaTestDataBuilder {
    
    private String nombre = "Juan";
    private String apellido = "Garcia";
    private LocalDate fechaInicial = null;
    private LocalDate fechaFinal = null;

    public PersonaBusquedaAvanzadaTestDataBuilder conNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public PersonaBusquedaAvanzadaTestDataBuilder conApellido(String apellido){
        this.apellido = apellido;
        return this;
    }
    
    public PersonaBusquedaAvanzadaTestDataBuilder conFechaInicial(LocalDate fechaInicial){
        this.fechaInicial = fechaInicial;
        return this;
    }

    public PersonaBusquedaAvanzadaTestDataBuilder conFechaFinal(LocalDate fechaFinal){
        this.fechaFinal = fechaFinal;
        return this;
    }

    public PersonaBusquedaAvanzada build() {
        return new PersonaBusquedaAvanzada(
            nombre,
            apellido,
            fechaInicial,
            fechaFinal);
    }

    public static PersonaBusquedaAvanzadaTestDataBuilder unaPersonaBusquedaAvanzada(){
        return new PersonaBusquedaAvanzadaTestDataBuilder();
    }
}

