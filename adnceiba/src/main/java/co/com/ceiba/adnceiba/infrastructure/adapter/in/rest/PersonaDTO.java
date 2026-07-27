package co.com.ceiba.adnceiba.infrastructure.adapter.in.rest;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;

@Schema(
    name = "Persona",
    description = "Representa la información de una persona del sistema.")
public class PersonaDTO {

    @Schema(
        description = "Identificador único de la persona.",
        example = "1",
        accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(
        description = "Nombre de la persona.",
        example = "Juan Esteban",
        requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "El nombre es obligatorio")
    @Pattern(
        regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$",
        message = "El nombre solo puede contener letras (a-z, A-z)")
    private String nombre;

    @Schema(
        description = "Apellido de la persona.",
        example = "García Castro",
        requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "El apellido es obligatorio")
    @Pattern(
        regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$",
        message = "El apellido solo puede contener letras (a-z, A-Z)")
    private String apellido;

    @Schema(
        description = "Correo electrónico de la persona.",
        example = "juan.garcia@correo.com",
        requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "El email no puede estar vacío")
    @Pattern(
        regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$",
        message = "El email debe tener un formato válido y sin caracteres especiales")
    private String email;

    @Schema(
        description = "Fecha de nacimiento de la persona.",
        example = "2000-05-15",
        requiredMode = Schema.RequiredMode.REQUIRED)
    @AssertTrue(message = "La persona no puede tener más de 100 años")
    @JsonIgnore
    public boolean isFechaNacimientoValida() { 
        return fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now().minusYears(100));}
    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @PastOrPresent(message = "La fecha de nacimiento no puede ser futura")
    @JsonFormat(pattern= "yyyy-MM-dd")
    private LocalDate fechaNacimiento;

    public PersonaDTO(Long id, String nombre, String apellido, String email, LocalDate fechaNacimiento) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.fechaNacimiento = fechaNacimiento;
    }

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

    @Override
    public String toString() {
        return "PersonaDTO [id=" + id + ", nombre=" + nombre + ", apellido=" + apellido + ", email=" + email
                + ", fechaNacimiento=" + fechaNacimiento + "]";
    }
}