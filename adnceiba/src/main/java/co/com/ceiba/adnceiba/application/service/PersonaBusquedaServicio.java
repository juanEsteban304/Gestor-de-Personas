package co.com.ceiba.adnceiba.application.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.in.PersonaBusquedaPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto;

public class PersonaBusquedaServicio implements PersonaBusquedaPuerto{

    private final PersonaRepositorioConsultaPuerto repositorioConsulta;

    public PersonaBusquedaServicio(PersonaRepositorioConsultaPuerto repositorioConsulta) {
        this.repositorioConsulta = repositorioConsulta;
    }
    
    @Override
    public Page<Persona> busquedaAvanzada(String nombre, String apellido, Integer edad,Pageable pageable) {
        return repositorioConsulta.busquedaAvanzada(nombre, apellido, edad, pageable);

    }
}
