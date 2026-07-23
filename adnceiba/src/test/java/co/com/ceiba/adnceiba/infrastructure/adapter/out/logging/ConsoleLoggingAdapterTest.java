package co.com.ceiba.adnceiba.infrastructure.adapter.out.logging;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ConsoleLoggingAdapterTest {

    @InjectMocks
    private ConsoleLoggingAdapter consoleLoggingAdapter;

    private static final String MENSAJE = "Mensaje";
    private static final String OBJETO = "Objeto";
    private static final Long OBJETO_LONG = 26L;
    private static final Throwable THROWABLE =  new Exception("Error");

    @Test
    @DisplayName("Debe registrar un mensaje")
    void debeRegistrarMensaje_CuandoSeEnviaUnMensaje() {
        assertDoesNotThrow(() -> consoleLoggingAdapter.info(MENSAJE));
    }

    @Test
    @DisplayName("Debe registrar un mensaje con un objeto")
    void debeRegistrarMensajeConObjeto_CuandoSeEnviaUnMensaje() {
        assertDoesNotThrow(() -> consoleLoggingAdapter.info(MENSAJE,OBJETO));
    }
    
    @Test
    @DisplayName("Debe registrar un mensaje con un objeto tipo Long")
    void debeRegistrarMensajeConObjetoTipoLong_CuandoSeEnviaUnMensaje() {
        assertDoesNotThrow(() -> consoleLoggingAdapter.info(MENSAJE,OBJETO_LONG));
    }

    @Test
    @DisplayName("Debe registrar un mensaje de advertencia")
    void debeRegistrarMensajeWarn_CuandoSeEnviaUnMensaje() {
        assertDoesNotThrow(() -> consoleLoggingAdapter.warn(MENSAJE));
    }

    @Test
    @DisplayName("Debe registrar un mensaje de error")
    void debeRegistrarMensajeError_CuandoSeEnviaUnMensaje() {
        assertDoesNotThrow(() -> consoleLoggingAdapter.error(MENSAJE));
    }

    @Test
    @DisplayName("Debe registrar un mensaje de error con throwable")
    void debeRegistrarMensajeErrorThrowable_CuandoSeEnviaUnMensajeConExcepcion() {
        assertDoesNotThrow(() -> consoleLoggingAdapter.error(MENSAJE,THROWABLE));
    }
}
