package co.com.ceiba.adnceiba.infrastructure.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.PrintWriter;
import java.io.StringWriter;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

class ContentTypeInterceptorTest {

    private static final String RECHAZAR_PETICION = "Debería rechazar la petición arrojando false";
    private static final String POST_JSON_VALIDO_PASAR = "Un POST con application/json válido debería pasar";
    private static final String LAS_PETICIONES_GET = "Las peticiones GET deberían pasar libremente";
    private ContentTypeInterceptor interceptor;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private Object handler;
    private PrintWriter printWriter;

    @SuppressWarnings("unused")
    @BeforeEach
    void setUp() throws Exception {
        interceptor = new ContentTypeInterceptor();
        request = Mockito.mock(HttpServletRequest.class);
        response = Mockito.mock(HttpServletResponse.class);
        handler = new Object();

        StringWriter stringWriter = new StringWriter();
        printWriter = new PrintWriter(stringWriter);
    }

    @SuppressWarnings("null")
    @Test
    void debePermitirPeticionesGetSinValidarContentType() throws Exception {
        when(request.getMethod()).thenReturn("GET");

        boolean resultado = interceptor.preHandle(request, response, handler);

        assertTrue(resultado, LAS_PETICIONES_GET);
    }

    @SuppressWarnings("null")
    @Test
    void debePermitirPeticionPostConContentTypeJsonValido() throws Exception {
        
        when(request.getMethod()).thenReturn("POST");
        when(request.getContentType()).thenReturn("application/json");
        when(response.getWriter()).thenReturn(printWriter);

        boolean resultado = interceptor.preHandle(request, response, handler);

        assertTrue(resultado, POST_JSON_VALIDO_PASAR);
    }

    @SuppressWarnings("null")
    @Test
    void debeRechazarPeticionPostConContentTypeInvalido() throws Exception {
        when(request.getMethod()).thenReturn("POST");
        when(request.getContentType()).thenReturn("text/plain");
        when(response.getWriter()).thenReturn(printWriter);

        boolean resultado = interceptor.preHandle(request, response, handler);

        assertFalse(resultado, RECHAZAR_PETICION);
        Mockito.verify(response).setStatus(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
    }
}