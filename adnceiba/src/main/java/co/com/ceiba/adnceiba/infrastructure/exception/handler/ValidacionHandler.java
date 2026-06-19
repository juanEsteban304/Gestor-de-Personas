package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ValidacionHandler {

    private static final String ERROR_INTERNO = "Ha ocurrido un error interno del sistema";
    private final Environment env;

    public ValidacionHandler (Environment env){
     this.env = env;
    }

    @ExceptionHandler(
        MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>>
            manejar(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
            .forEach(e -> errores.put(
                e.getField(), e.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(errores);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,String>> manejarExcepcionGlobal(Exception ex) {
        String mensajeRespuesta = ERROR_INTERNO;
        
        boolean esProduccion = java.util.Arrays.asList(env.getActiveProfiles()).contains("prod");
        if (!esProduccion) {
            mensajeRespuesta = ex.getMessage() != null ? ex.getMessage() : ex.toString();
        }
        
        Map<String, String> error = new java.util.HashMap<>();
        error.put("error", mensajeRespuesta);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}