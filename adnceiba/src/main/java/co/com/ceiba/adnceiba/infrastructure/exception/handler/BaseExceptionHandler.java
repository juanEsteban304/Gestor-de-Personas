package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;

public abstract class BaseExceptionHandler {

    private static final String CLAVE_ERROR = "error";
    protected final LogginRepositoryPuerto logginRepositoryPuerto;

     public BaseExceptionHandler(LogginRepositoryPuerto logginRepositoryPuerto) {
        this.logginRepositoryPuerto = logginRepositoryPuerto;
    }

    @SuppressWarnings("null")
    protected ResponseEntity<Map<String, String>>
            construirRespuestaError(
                String mensaje, HttpStatus status) {
        Map<String, String> error = new HashMap<>();
        error.put(CLAVE_ERROR, mensaje);
        logginRepositoryPuerto.error(mensaje);
        return ResponseEntity.status(status).body(error);
    }
}