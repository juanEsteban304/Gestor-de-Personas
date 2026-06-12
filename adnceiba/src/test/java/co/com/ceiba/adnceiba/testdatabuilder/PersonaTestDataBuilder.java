package co.com.ceiba.adnceiba.testdatabuilder;

import java.time.LocalDate;

import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.infrastructure.adapter.in.rest.PersonaDTO;
import co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence.PersonaEntidad;

public class PersonaTestDataBuilder {

    private Long id = 1L;
    private String nombre = "Juan";
    private String apellido = "García";
    private String email = "juan.garcia@ceiba.com.co";
    private LocalDate fechaNacimiento = LocalDate.of(2000, 01, 15);

    public PersonaTestDataBuilder conId(Long id) {
        this.id = id;
        return this;
    }

    public PersonaTestDataBuilder conNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public PersonaTestDataBuilder conApellido(String apellido) {
        this.apellido = apellido;
        return this;
    }

    public PersonaTestDataBuilder conEmail(String email) {
        this.email = email;
        return this;
    }

    public PersonaTestDataBuilder conFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
        return this;
    }

    public Persona build() {
        return new Persona(id, nombre, apellido, email, fechaNacimiento);
    }

    public PersonaDTO buildDTO() {
        return new PersonaDTO(id, nombre, apellido, email, fechaNacimiento);
    }

    public PersonaEntidad buildEntidad() {
        return new PersonaEntidad(id, nombre, apellido, email, fechaNacimiento);
    }

    public static PersonaTestDataBuilder unaPersona() {
        return new PersonaTestDataBuilder();
    }
}