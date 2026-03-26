package co.com.ceiba.adnceiba.dto;

import java.time.LocalDate;

//import org.hibernate.validator.constraints.Range;

import com.fasterxml.jackson.annotation.JsonFormat;//como se ven las fechas en JSON

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
public class PersonaDTO {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "El nombre solo puede contener letras (A-Z, a-z)")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Pattern(regexp = "^[a-zA-Z]{ñ}+$", message = "El Apellido solo puede contener letras (A-Z, a-z)")
    private String apellido;

    @Email(message = "El email debe tener un formato válido")
    //@Pattern(regexp = "^[a-zA-Z0-9]$", message = "la rama debe ser alfanumérico y tener exactamente 3 caracteres")
    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", 
          message = "El email no puede contener caracteres especiales como la ñ o tildes")
    private String email;

    @Past(message = "La fecha de nacimiento no puede ser futura")
    //@Range(min = 1950, message = "El año de nacimiento no puede ser menor a 1950")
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