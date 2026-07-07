package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import co.com.ceiba.adnceiba.domain.exception.DataNotFoundException;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.infrastructure.utilidades.MensajesLogInfra;

@RestControllerAdvice
public class DataNotFoundHandler
        extends BaseExceptionHandler {

    public DataNotFoundHandler(LogginRepositoryPuerto logginRepositoryPuerto) {
        super(logginRepositoryPuerto);
    }

    @ExceptionHandler(DataNotFoundException.class)
    public ResponseEntity<Map<String, String>>
            manejar(DataNotFoundException ex) {
            logginRepositoryPuerto.error(MensajesLogInfra.ERROR_CON_LA_PETICION);
        return construirRespuestaError(
            ex.getMessage(), HttpStatus.NOT_FOUND);
    }
}