package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public abstract class BaseExceptionHandler {

    private static final String CLAVE_ERROR = "error";

    @SuppressWarnings("null")
    protected ResponseEntity<Map<String, String>>
            construirRespuestaError(
                String mensaje, HttpStatus status) {
        Map<String, String> error = new HashMap<>();
        error.put(CLAVE_ERROR, mensaje);
        return ResponseEntity.status(status).body(error);
    }
}