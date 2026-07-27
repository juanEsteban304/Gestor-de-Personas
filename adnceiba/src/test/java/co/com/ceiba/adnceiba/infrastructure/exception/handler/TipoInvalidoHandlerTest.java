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
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;

@ExtendWith(MockitoExtension.class)
public class TipoInvalidoHandlerTest {
    
    @Mock
    private LogginRepositoryPuerto logginRepositoryPuerto;
    @Mock
    private MethodArgumentTypeMismatchException methodArgumentTypeMismatchException;
    @InjectMocks
    private TipoInvalidoHandler tipoInvalidoHandler;

    private static final String ID_INVALIDO = "El ID debe ser un número entero válido";

    @SuppressWarnings("null")
    @Test
    @DisplayName("Debe retornar mensaje descriptivo cuando envian un numero invalido")
    void debeRetornarMensajeDescriptivo_CuandoEnviaNumeroInvalido() {
        String mensaje = ID_INVALIDO;

        when(methodArgumentTypeMismatchException.getMessage()).thenReturn(mensaje);
        ResponseEntity<Map<String, String>> respuesta = tipoInvalidoHandler.manejar(methodArgumentTypeMismatchException);

        assertEquals(HttpStatus.BAD_REQUEST,respuesta.getStatusCode());
        assertEquals(mensaje,respuesta.getBody().get("error") );
        verify(logginRepositoryPuerto).error(mensaje, methodArgumentTypeMismatchException);
    }

}
