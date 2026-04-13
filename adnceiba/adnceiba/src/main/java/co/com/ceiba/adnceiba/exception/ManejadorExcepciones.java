package co.com.ceiba.adnceiba.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class ManejadorExcepciones {

    /**
     * Maneja los errores de validación de los campos de entrada.
     * Se activa cuando una petición contiene datos que no cumplen las restricciones
     * declaradas con anotaciones como {@code @NotBlank}, {@code @Email} o {@code @Past}.
     *
     * @param ex la excepción lanzada por Spring cuando falla la validación del request body
     * @return respuesta HTTP 400 Bad Request con un mapa de campo → mensaje de error
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> manejarErroresDeValidacion(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errores.put(error.getField(), error.getDefaultMessage())
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
    }

    /**
     * Maneja los errores producidos cuando un recurso solicitado no existe en la base de datos.
     * Se activa cuando el servicio lanza una {@link DataNotFoundException}, por ejemplo al
     * buscar una persona con un ID que no está registrado.
     *
     * @param ex la excepción lanzada por la capa de servicio indicando que el dato no fue encontrado
     * @return respuesta HTTP 404 Not Found con un mapa que contiene el mensaje de error
     */
    @ExceptionHandler(DataNotFoundException.class)
    public ResponseEntity<Map<String, String>> manejarDatoNoEncontrado(DataNotFoundException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    //Maneja Errors de Email
    @ExceptionHandler(EmailException.class)
    public ResponseEntity<Map<String, String>> manejarEmailException(EmailException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    //Maneja errores si el ID no es un numero valido 
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, String>> manejarTipoInvalido(MethodArgumentTypeMismatchException ex){
        Map<String, String> error = new HashMap<>();
        error.put("error", "El ID debe ser un numero entero valido");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}