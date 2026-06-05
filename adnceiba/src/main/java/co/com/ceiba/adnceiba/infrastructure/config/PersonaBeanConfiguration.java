package co.com.ceiba.adnceiba.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import co.com.ceiba.adnceiba.application.service.PersonaComandoServicio;
import co.com.ceiba.adnceiba.application.service.PersonaConsultaServicio;
import co.com.ceiba.adnceiba.application.service.PersonaValidador;
import co.com.ceiba.adnceiba.domain.port.in.PersonaComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.in.PersonaConsultaPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto;

@Configuration 
public class PersonaBeanConfiguration {

    @Bean
    public PersonaValidador personaValidador(PersonaRepositorioConsultaPuerto repositorioConsulta) {
        return new PersonaValidador(repositorioConsulta);
    }

    @Bean
    public PersonaConsultaPuerto personaConsultaPuerto(PersonaRepositorioConsultaPuerto repositorioConsulta) {
        return new PersonaConsultaServicio(repositorioConsulta);
    }

    @Bean
    public PersonaComandoPuerto personaComandoPuerto(
            PersonaRepositorioConsultaPuerto repositorioConsulta,
            PersonaRepositorioComandoPuerto repositorioComando,
            PersonaValidador personaValidador) {
        return new PersonaComandoServicio(repositorioConsulta, repositorioComando, personaValidador);
    }
}
