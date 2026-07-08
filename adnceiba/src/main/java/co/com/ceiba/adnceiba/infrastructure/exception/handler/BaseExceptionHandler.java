package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.infrastructure.utilidades.MensajesLogInfra;

public abstract class BaseExceptionHandler {

    private static final String CLAVE_ERROR = "error";
    protected final LogginRepositoryPuerto logginRepositoryPuerto;

     public BaseExceptionHandler(LogginRepositoryPuerto logginRepositoryPuerto) {
        this.logginRepositoryPuerto = logginRepositoryPuerto;
    }

    protected ResponseEntity<Map<String, String>>
            construirRespuestaError(
                String mensaje, HttpStatus status) {
        Map<String, String> error = new HashMap<>();
        error.put(CLAVE_ERROR, mensaje);
        logginRepositoryPuerto.error(MensajesLogInfra.ERROR_CON_LA_PETICION);
        return ResponseEntity.status(status).body(error);
    }
}