package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import java.util.Map;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;

@ExtendWith(MockitoExtension.class)
public class ExcepcionGlobalHandlerTest {
    
    @Mock
    private Environment env;
    @Mock
    private LogginRepositoryPuerto logginRepositoryPuerto;

    private ExcepcionGlobalHandler excepcionGlobalHandler;

    @SuppressWarnings("unused")
    @BeforeEach
    void setUp() { excepcionGlobalHandler = new ExcepcionGlobalHandler(env, logginRepositoryPuerto);
    }

    private static final String PROD = "prod";
    private static final String DEV = "dev";
    private static final String ERROR = "error";
    private static final String MENSAJE_DE_ERROR = "Mensaje de Error";
    private static final String ERROR_INTERNO_DEL_SISTEMA = "Ha ocurrido un error interno del sistema";

    @Test
    @DisplayName("Debe retornar mensaje genérico cuando el ambiente es producción")
    void debeRetornarMensajeGenerico_CuandoAmbienteEsProduccion() {
        Exception exception = new Exception(ERROR_INTERNO_DEL_SISTEMA);

        when(env.getActiveProfiles()).thenReturn(new String[] { PROD});

        ResponseEntity<Map<String, String>> respuesta = excepcionGlobalHandler.manejarExcepcionGlobal(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, respuesta.getStatusCode());
        assertEquals(ERROR_INTERNO_DEL_SISTEMA,Objects.requireNonNull(respuesta.getBody()).get(ERROR));
        verify(logginRepositoryPuerto).error(exception.getMessage(), exception);
    }

    @Test
    @DisplayName("Debe retornar el mensaje de la excepción cuando el ambiente no es producción")
    void debeRetornarMensajeExcepcion_CuandoAmbienteNoEsProduccion() {
        Exception exception = new Exception(MENSAJE_DE_ERROR);

        when(env.getActiveProfiles()).thenReturn(new String[] {DEV});

        ResponseEntity<Map<String, String>> respuesta = excepcionGlobalHandler.manejarExcepcionGlobal(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, respuesta.getStatusCode());
        assertEquals(MENSAJE_DE_ERROR,Objects.requireNonNull(respuesta.getBody()).get(ERROR));
        verify(logginRepositoryPuerto).error(exception.getMessage(), exception);
    }

    @Test
    @DisplayName("Debe retornar el toString de la excepción cuando el mensaje es nulo")
    void debeRetornarToString_CuandoMensajeEsNulo() {
        Exception exception = new Exception((String) null);

        when(env.getActiveProfiles()).thenReturn(new String[] {DEV});

        ResponseEntity<Map<String, String>> respuesta = excepcionGlobalHandler.manejarExcepcionGlobal(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, respuesta.getStatusCode());
        assertEquals(exception.toString(),Objects.requireNonNull(respuesta.getBody()).get(ERROR));
        verify(logginRepositoryPuerto).error(exception.getMessage(), exception);
    }
}
