package co.com.ceiba.adnceiba.application.service;

import java.time.LocalDate;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import co.com.ceiba.adnceiba.application.mapeador.PersonaMapeador;
import co.com.ceiba.adnceiba.domain.model.Pagination;
import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.model.PersonaBusquedaAvanzada;
import co.com.ceiba.adnceiba.domain.port.in.PersonaBusquedaPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto;

public class PersonaBusquedaServicio implements PersonaBusquedaPuerto {

    private final PersonaRepositorioConsultaPuerto repositorioConsulta;
    private final PersonaMapeador personaMapeador;

    public PersonaBusquedaServicio(PersonaRepositorioConsultaPuerto repositorioConsulta,
            PersonaMapeador personaMapeador) {
        this.repositorioConsulta = repositorioConsulta;
        this.personaMapeador = personaMapeador;
    }

    @Override
    public Page<Persona> busquedaAvanzada(Pagination pagination) {
        PersonaBusquedaAvanzada personaBusquedaAvanzada = getPersonaBusquedaAvanzada(pagination.getNombre(),
                pagination.getApellido(), pagination.getEdad());
        String[] separador = pagination.getSort().split(",");
        String campo = separador[0];
        Sort.Direction direccion = Sort.Direction.fromString(separador[1]);

        Pageable pageable = PageRequest.of(pagination.getPage(), pagination.getSize(), Sort.by(direccion, campo));
        return repositorioConsulta.busquedaAvanzada(personaBusquedaAvanzada, pageable);

    }

    private PersonaBusquedaAvanzada getPersonaBusquedaAvanzada(String nombre, String apellido, Integer edad) {

        LocalDate fechaInicial = null;
        LocalDate fechaFinal = null;

        if (edad != null) {
            LocalDate fechaActual = LocalDate.now();
            int anoNacimiento = fechaActual.getYear() - edad; // 2006
            fechaInicial = LocalDate.of(anoNacimiento - 1, fechaActual.getMonthValue(), fechaActual.getDayOfMonth());// 2006-1
                                                                                                                     // año
                                                                                                                     // ->
                                                                                                                     // 2005,
                                                                                                                     // 2005-07-10
            fechaFinal = LocalDate.of(anoNacimiento, fechaActual.getMonthValue(), fechaActual.getDayOfMonth());// 2006-07-10
        }

        PersonaBusquedaAvanzada personaBusquedaAvanzada = personaMapeador.mapearPersonaBusquedaAvanzada(nombre,
                apellido, fechaInicial, fechaFinal);
        return personaBusquedaAvanzada;
    }
}
