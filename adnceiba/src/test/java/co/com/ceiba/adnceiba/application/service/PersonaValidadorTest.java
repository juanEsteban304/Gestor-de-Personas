package co.com.ceiba.adnceiba.application.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import co.com.ceiba.adnceiba.domain.exception.EmailException;
import co.com.ceiba.adnceiba.domain.port.out.PersonaRepositorioConsultaPuerto;

@ExtendWith(MockitoExtension.class)
public class PersonaValidadorTest {
    
    @Mock
    private PersonaRepositorioConsultaPuerto repositorioConsulta;
    @InjectMocks
    private PersonaValidador personaValidador;

    private static final String EMAIL = "juan.garcia@ceiba.com.co";
    public static final Long ID_EXCLUIDO = 1L;
    private static final String MENSAJE_EMAIL_YA_EN_USO = "El Email ya esta en uso";

    @Test
    @DisplayName("Debe validar correctamente cuando el email no está en uso")
    void debeValidarEmail_CuandoElEmailNoEstaEnUso(){
        when(repositorioConsulta.existeEmailParaOtroId(EMAIL, ID_EXCLUIDO)).thenReturn(false);

        assertDoesNotThrow(()-> personaValidador.validarEmailUnico(EMAIL, ID_EXCLUIDO));
        verify(repositorioConsulta).existeEmailParaOtroId(EMAIL, ID_EXCLUIDO);
    }
    
    @Test
    @DisplayName("Debe retornar mensaje de Email en uso")
    void debeRetornarMensaje_CuandoElEmailEstaEnUso(){
        when(repositorioConsulta.existeEmailParaOtroId(EMAIL, ID_EXCLUIDO)).thenReturn(true);
        EmailException exception = assertThrows(EmailException.class, () -> personaValidador.validarEmailUnico(EMAIL, ID_EXCLUIDO));

        assertEquals(MENSAJE_EMAIL_YA_EN_USO, exception.getMessage());
        verify(repositorioConsulta).existeEmailParaOtroId(EMAIL, ID_EXCLUIDO);
    }
}
