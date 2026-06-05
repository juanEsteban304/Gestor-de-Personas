package co.com.ceiba.adnceiba.application.service;

import co.com.ceiba.adnceiba.domain.exception.EmailException;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto; 

public class PersonaValidador {

    private static final String MENSAJE_EMAIL_YA_EN_USO = "El Email ya esta en uso";
    private final PersonaRepositorioConsultaPuerto repositorioConsulta;

    public PersonaValidador(PersonaRepositorioConsultaPuerto repositorioConsulta) {
        this.repositorioConsulta = repositorioConsulta;
    }

    public void validarEmailUnico(String email, Long idExcluido) {
        if (repositorioConsulta.existeEmailParaOtroId(email, idExcluido)) {
            throw new EmailException(MENSAJE_EMAIL_YA_EN_USO);
        }
    }
}

