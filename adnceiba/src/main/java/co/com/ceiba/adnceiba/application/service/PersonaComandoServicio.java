package co.com.ceiba.adnceiba.application.service;


import co.com.ceiba.adnceiba.domain.exception.DataNotFoundException;
import co.com.ceiba.adnceiba.domain.exception.EmailException;
import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.in.PersonaComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto;

public class PersonaComandoServicio implements PersonaComandoPuerto {

    private static final String MENSAJE_ERROR = "Persona no encontrada con el ID ingresado: ";
    private static final String MENSAJE_EMAIL_YA_EN_USO = "El Email ya esta en uso";

    private final PersonaRepositorioConsultaPuerto repositorioConsulta; // ← para validar
    private final PersonaRepositorioComandoPuerto repositorioComando;   // ← para escribir
    private final PersonaValidador personaValidador;

    public PersonaComandoServicio(PersonaRepositorioConsultaPuerto repositorioConsulta,
                                  PersonaRepositorioComandoPuerto repositorioComando,
                                  PersonaValidador personaValidador) {
        this.repositorioConsulta = repositorioConsulta;
        this.repositorioComando = repositorioComando;
        this.personaValidador = personaValidador;
    }

    private Persona buscarPersonaOLanzarExcepcion(Long id) {
        return repositorioConsulta.buscarPorId(id)
                .orElseThrow(() -> new DataNotFoundException(MENSAJE_ERROR + id));
    }

    private void validarEmailUnico(String email, Long idExcluido) {
        if (repositorioConsulta.existeEmailParaOtroId(email, idExcluido)) {
            throw new EmailException(MENSAJE_EMAIL_YA_EN_USO);
        }
    }

    @Override
    public Persona crearPersona(Persona persona) {
        personaValidador.validarEmailUnico(persona.getEmail(), 0L);
        return repositorioComando.guardar(persona);
    }

    @Override
    public Persona actualizarPersona(Long id, Persona personaActualizada) {
        Persona personaExistente = buscarPersonaOLanzarExcepcion(id);
        validarEmailUnico(personaActualizada.getEmail(), id);
        personaExistente.setNombre(personaActualizada.getNombre());
        personaExistente.setApellido(personaActualizada.getApellido());
        personaExistente.setEmail(personaActualizada.getEmail());
        personaExistente.setFechaNacimiento(personaActualizada.getFechaNacimiento());
        return repositorioComando.guardar(personaExistente);
    }

    @Override
    public void eliminarPersona(Long id) {
        buscarPersonaOLanzarExcepcion(id);
        repositorioComando.eliminar(id);
    }
}