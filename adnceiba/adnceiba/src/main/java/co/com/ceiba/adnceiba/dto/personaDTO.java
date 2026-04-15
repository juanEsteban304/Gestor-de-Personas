package co.com.ceiba.adnceiba.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;//como se ven las fechas en JSON

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
public class PersonaDTO {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Pattern(
        regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$",
        message = "El nombre solo puede contener letras (a-z, A-z)")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Pattern(
        regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$",
        message = "El apellido solo puede contener letras (a-z, A-Z)")
    private String apellido;

    @NotBlank(message = "El email no puede estar vacío")
    @Pattern(
        regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$",
        message = "El email debe tener un formato válido y sin caracteres especiales")
    private String email;

    @Past(message = "La fecha de nacimiento no puede ser futura")
    @JsonFormat(pattern= "yyyy-MM-dd")
    private LocalDate fechaNacimiento;

    // Constructor vacío
    public PersonaDTO() {
    }

    // Constructor con parámetros
    public PersonaDTO(Long id, String nombre, String apellido, String email, LocalDate fechaNacimiento) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.fechaNacimiento = fechaNacimiento;
    }

    //Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
}