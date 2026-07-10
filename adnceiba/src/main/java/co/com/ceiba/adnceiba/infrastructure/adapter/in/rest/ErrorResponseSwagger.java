package co.com.ceiba.adnceiba.infrastructure.adapter.in.rest;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
    name = "ErrorResponse",
    description = "Representa la estructura estándar de los errores de la API.")
public class ErrorResponseSwagger {
    @Schema(
        description = "Mensaje descriptivo del error.",
        example = "Persona no encontrada con id ingresado" )
    private String error;

    public ErrorResponseSwagger() {
    }

    public ErrorResponseSwagger(String error) {
        this.error = error;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
