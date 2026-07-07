package co.com.ceiba.adnceiba.application.service;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import co.com.ceiba.adnceiba.application.mapeador.PersonaMapeador;
import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.model.PersonaBusquedaAvanzada;
import co.com.ceiba.adnceiba.domain.port.in.PersonaBusquedaPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto;

public class PersonaBusquedaServicio implements PersonaBusquedaPuerto {

    private final PersonaRepositorioConsultaPuerto repositorioConsulta;
    private final PersonaMapeador personaMapeador;

    public PersonaBusquedaServicio(PersonaRepositorioConsultaPuerto repositorioConsulta,PersonaMapeador personaMapeador) {
        this.repositorioConsulta = repositorioConsulta;
        this.personaMapeador = personaMapeador;
    }

    @Override
    public Page<Persona> busquedaAvanzada(String nombre, String apellido, Integer edad, Pageable pageable) {
        PersonaBusquedaAvanzada personaBusquedaAvanzada = getPersonaBusquedaAvanzada(nombre, apellido, edad);

        return repositorioConsulta.busquedaAvanzada(personaBusquedaAvanzada, pageable);

    }

    private PersonaBusquedaAvanzada getPersonaBusquedaAvanzada(String nombre, String apellido, Integer edad) {
        LocalDate fechaActul = LocalDate.now();
        int anoNacimiento = fechaActul.getYear() - edad;
        LocalDate fechaInicial = LocalDate.of(anoNacimiento, 01, 01);
        LocalDate fechaFinal = LocalDate.of(anoNacimiento, fechaActul.getMonthValue(), fechaActul.getDayOfMonth());

        PersonaBusquedaAvanzada personaBusquedaAvanzada = personaMapeador.mapearPersonaBusquedaAvanzada(nombre, apellido, fechaInicial, fechaFinal);
        return personaBusquedaAvanzada;
    }
}
