package co.com.ceiba.adnceiba.domain.port.in;

import org.springframework.data.domain.Page;

import co.com.ceiba.adnceiba.domain.model.Pagination;
import co.com.ceiba.adnceiba.domain.model.Persona;

public interface  PersonaBusquedaPuerto {

    Page<Persona> busquedaAvanzada(Pagination pagination);
    
}
