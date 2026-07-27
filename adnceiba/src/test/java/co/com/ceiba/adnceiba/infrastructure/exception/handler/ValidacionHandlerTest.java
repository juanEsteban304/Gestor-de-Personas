package co.com.ceiba.adnceiba.infrastructure.exception.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;

@ExtendWith(MockitoExtension.class)
public class ValidacionHandlerTest {

    @Mock
    private LogginRepositoryPuerto logginRepositoryPuerto;
    @Mock
    private MethodArgumentNotValidException methodArgumentNotValidException;
    @Mock
    private BindingResult bindingResult;
    @InjectMocks
    private ValidacionHandler validacionHandler;

    private static final String ERROR = "Error de validación";
    private static final String NOMBRE_OBLIGATORIO = "El nombre es obligatorio";
    private static final String NOMBRE = "nombre";
    private static final String PERSONA = "persona";

    @SuppressWarnings("null")
    @Test
    @DisplayName("Debe retornar los errores de validación cuando los datos son inválidos")
    void debeRetornarErroresValidacion_CuandoLosDatosSonInvalidos(){
        FieldError error = new FieldError(PERSONA, NOMBRE, NOMBRE_OBLIGATORIO);
        
        when(methodArgumentNotValidException.getBindingResult()).thenReturn(bindingResult);
        when(bindingResult.getFieldErrors()).thenReturn(List.of(error));
        when(methodArgumentNotValidException.getMessage()).thenReturn(ERROR);

        ResponseEntity<Map<String, String>> respuesta =
                validacionHandler.manejar(methodArgumentNotValidException);

        assertEquals(HttpStatus.BAD_REQUEST, respuesta.getStatusCode());

        assertEquals(NOMBRE_OBLIGATORIO,respuesta.getBody().get(NOMBRE));
        verify(methodArgumentNotValidException).getBindingResult();
        verify(bindingResult).getFieldErrors();
        verify(logginRepositoryPuerto).error(ERROR, methodArgumentNotValidException);
    }
    
}
