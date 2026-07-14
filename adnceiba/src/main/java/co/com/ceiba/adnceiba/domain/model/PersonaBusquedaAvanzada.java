package co.com.ceiba.adnceiba.domain.model;

import java.time.LocalDate;

public class PersonaBusquedaAvanzada {

    private String nombre;
    private String apellido;
    private LocalDate fechaInicio;
    private LocalDate fechaFinal;

    public PersonaBusquedaAvanzada(String nombre, String apellido,LocalDate fechaInicio,LocalDate fechaFinal) {
        this.apellido = apellido;
        this.fechaFinal = fechaFinal;
        this.fechaInicio = fechaInicio;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(LocalDate fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    @Override
    public String toString() {
        StringBuilder persona = new StringBuilder();
        persona.append("PersonaBusquedaAvanzada{");
        persona.append("nombre=").append(nombre);
        persona.append(", apellido=").append(apellido);
        persona.append(", fechaInicio=").append(fechaInicio);
        persona.append(", fechaFinal=").append(fechaFinal);
        persona.append('}');
        return persona.toString();
    }
}
