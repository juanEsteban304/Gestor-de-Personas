package co.com.ceiba.adnceiba.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import co.com.ceiba.adnceiba.application.mapeador.PersonaMapeador;
import co.com.ceiba.adnceiba.application.service.PersonaBusquedaServicio;
import co.com.ceiba.adnceiba.application.service.PersonaComandoServicio;
import co.com.ceiba.adnceiba.application.service.PersonaConsultaServicio;
import co.com.ceiba.adnceiba.application.service.PersonaValidador;
import co.com.ceiba.adnceiba.domain.port.in.PersonaBusquedaPuerto;
import co.com.ceiba.adnceiba.domain.port.in.PersonaComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.in.PersonaConsultaPuerto;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto;
import co.com.ceiba.adnceiba.infrastructure.adapter.out.logging.ConsoleLoggingAdapter;

@Configuration 
public class PersonaBeanConfiguration {

    @Bean
    public PersonaValidador personaValidador(PersonaRepositorioConsultaPuerto repositorioConsulta) {
        return new PersonaValidador(repositorioConsulta);
    }

    @Bean
    public PersonaConsultaPuerto personaConsultaPuerto(PersonaRepositorioConsultaPuerto repositorioConsulta, LogginRepositoryPuerto logging) {
        return new PersonaConsultaServicio(repositorioConsulta, logging);
    }

    @Bean
    public PersonaComandoPuerto personaComandoPuerto(
            PersonaConsultaServicio personaConsultaServicio,
            PersonaRepositorioComandoPuerto repositorioComando,
            PersonaValidador personaValidador,
            PersonaMapeador personaMapeador,
            LogginRepositoryPuerto logginRepositoryPuerto) {
        return new PersonaComandoServicio(personaConsultaServicio,repositorioComando, personaValidador, personaMapeador, logginRepositoryPuerto);
    }

    @Bean
    public PersonaMapeador personaMapeador(LogginRepositoryPuerto logginRepositoryPuerto) {
        return new PersonaMapeador(logginRepositoryPuerto);
    }

    @Bean
    public PersonaBusquedaPuerto personaBusquedaPuerto( PersonaRepositorioConsultaPuerto repositorioConsulta, PersonaMapeador personaMapeador) {
        return new PersonaBusquedaServicio(repositorioConsulta, personaMapeador);
    }

    @Bean
    public LogginRepositoryPuerto logginRepositoryPuerto(){
        return new ConsoleLoggingAdapter();
    }
}
