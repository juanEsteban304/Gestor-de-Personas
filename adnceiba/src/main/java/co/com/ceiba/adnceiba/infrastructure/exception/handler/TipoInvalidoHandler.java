package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.infrastructure.utilidades.MensajesLogInfra;

@RestControllerAdvice
public class TipoInvalidoHandler
        extends BaseExceptionHandler {

    private static final String ID_INVALIDO =
        "El ID debe ser un número entero válido";

    public TipoInvalidoHandler(LogginRepositoryPuerto logginRepositoryPuerto) {
        super(logginRepositoryPuerto);
    }

    @ExceptionHandler(
        MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, String>>
            manejar(MethodArgumentTypeMismatchException ex) {
            logginRepositoryPuerto.error(MensajesLogInfra.ERROR_CON_LA_PETICION);
        return construirRespuestaError(
            ID_INVALIDO, HttpStatus.BAD_REQUEST);
    }
}