package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;

@RestControllerAdvice
public class ParametroFaltanteBusquedaAvanzadaHandler extends BaseExceptionHandler{
        private static final String MENSAJE1 = "El parametro (";
        private static final String MENSAJE2 = ") es obligatorio";

    public ParametroFaltanteBusquedaAvanzadaHandler(LogginRepositoryPuerto logginRepositoryPuerto) {
        super(logginRepositoryPuerto);
    }

    @ExceptionHandler(
        MissingServletRequestParameterException.class)
    public ResponseEntity<Map<String, String>>
            manejarParametroFaltante(MissingServletRequestParameterException ex) {
            logginRepositoryPuerto.error(ex.getMessage(), ex);
            String mensaje = MENSAJE1 + ex.getParameterName() + MENSAJE2;
        return construirRespuestaError(mensaje,HttpStatus.BAD_REQUEST);
    }
    
}
