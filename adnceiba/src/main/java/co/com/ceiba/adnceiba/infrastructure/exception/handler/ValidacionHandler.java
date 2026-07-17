package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;

@RestControllerAdvice
public class ValidacionHandler {

    private final LogginRepositoryPuerto logginRepositoryPuerto;

    public ValidacionHandler(LogginRepositoryPuerto logginRepositoryPuerto) {
        this.logginRepositoryPuerto = logginRepositoryPuerto;
    }

    @ExceptionHandler(
        MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>>
            manejar(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
            .forEach(e -> errores.put(
                e.getField(), e.getDefaultMessage()));
            logginRepositoryPuerto.error(ex.getMessage(), ex);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(errores);
    }
}