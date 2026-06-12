package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import co.com.ceiba.adnceiba.domain.exception.EmailException;

@RestControllerAdvice
public class EmailExceptionHandler
        extends BaseExceptionHandler {

    @ExceptionHandler(EmailException.class)
    public ResponseEntity<Map<String, String>>
            manejar(EmailException ex) {
        return construirRespuestaError(
            ex.getMessage(), HttpStatus.CONFLICT);
    }
}