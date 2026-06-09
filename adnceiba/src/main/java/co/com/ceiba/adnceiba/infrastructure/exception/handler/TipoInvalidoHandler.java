package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class TipoInvalidoHandler
        extends BaseExceptionHandler {

    private static final String ID_INVALIDO =
        "El ID debe ser un número entero válido";

    @ExceptionHandler(
        MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, String>>
            manejar(MethodArgumentTypeMismatchException ex) {
        return construirRespuestaError(
            ID_INVALIDO, HttpStatus.BAD_REQUEST);
    }
}