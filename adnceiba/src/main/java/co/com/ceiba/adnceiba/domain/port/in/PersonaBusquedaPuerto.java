package co.com.ceiba.adnceiba.domain.port.in;

import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;

import co.com.ceiba.adnceiba.domain.model.Persona;

public interface  PersonaBusquedaPuerto {

    Page<Persona> busquedaAvanzada(String nombre, String apellido, Integer edad, Integer page, Integer size, String sort);
    
}
