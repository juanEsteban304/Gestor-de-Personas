package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;

import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;

@ExtendWith(MockitoExtension.class)
public class ParametroFaltanteBusquedaAvanzadaHandlerTest {
    
    @Mock
    private LogginRepositoryPuerto logginRepositoryPuerto;

    @Mock
    private MissingServletRequestParameterException exception;

    @InjectMocks
    private ParametroFaltanteBusquedaAvanzadaHandler handler;

    private static final String PARAMETRO_FALTANTE = "edad";
    private static final String MENSAJE = "El parametro (" + PARAMETRO_FALTANTE + ") es obligatorio";
    
    @SuppressWarnings("null")
    @Test
    @DisplayName("Debe retornar mensaje indicando el parámetro obligatorio cuando falta un parámetro")
    void debeRetornarMensaje_CuandoFaltaParametro() {

        when(exception.getParameterName()).thenReturn(PARAMETRO_FALTANTE);
        when(exception.getMessage()).thenReturn(MENSAJE);

        ResponseEntity<Map<String, String>> respuesta = handler.manejarParametroFaltante(exception);

        assertEquals(HttpStatus.BAD_REQUEST, respuesta.getStatusCode());
        assertEquals(MENSAJE,respuesta.getBody().get("error"));
        verify(exception).getParameterName();
        verify(logginRepositoryPuerto).error(exception.getMessage(),exception);
    }
}
