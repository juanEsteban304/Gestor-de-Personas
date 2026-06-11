package co.com.ceiba.adnceiba.validador;

import org.springframework.stereotype.Component;

import co.com.ceiba.adnceiba.exception.EmailException;
import co.com.ceiba.adnceiba.repository.PersonaRepository;

@Component
public class PersonaValidador {

    private static final String MENSAJE_EMAIL_YA_EN_USO = "El Email ya está en uso";
    private final PersonaRepository personaRepository;

    public PersonaValidador(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    public void validarEmailUnico(String email, Long idExcluido) {
        if (personaRepository.existsByEmailAndIdNot(email, idExcluido)) {
            throw new EmailException(MENSAJE_EMAIL_YA_EN_USO);
        }
    }
}