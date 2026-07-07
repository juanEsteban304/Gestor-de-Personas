package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import java.util.Map;

import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.infrastructure.utilidades.MensajesLogInfra;

public class ExcepcionGlobalHandler {

    private static final String ERROR_INTERNO = "Ha ocurrido un error interno del sistema";
    private final Environment env;
    protected final LogginRepositoryPuerto logginRepositoryPuerto;

    public ExcepcionGlobalHandler (Environment env,LogginRepositoryPuerto logginRepositoryPuerto){
     this.env = env;
     this.logginRepositoryPuerto = logginRepositoryPuerto;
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
        logginRepositoryPuerto.error(MensajesLogInfra.ERROR_CON_LA_PETICION);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
    
}
