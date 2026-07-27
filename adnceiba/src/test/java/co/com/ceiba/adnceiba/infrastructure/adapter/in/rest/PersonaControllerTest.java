package co.com.ceiba.adnceiba.infrastructure.adapter.in.rest;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;

import co.com.ceiba.adnceiba.domain.exception.DataNotFoundException;
import co.com.ceiba.adnceiba.domain.exception.EmailException;
import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.in.PersonaBusquedaPuerto;
import co.com.ceiba.adnceiba.domain.port.in.PersonaComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.in.PersonaConsultaPuerto;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.infrastructure.utilidades.MensajesLogInfra;
import co.com.ceiba.adnceiba.testdatabuilder.PersonaTestDataBuilder;

@WebMvcTest(PersonaController.class)
class PersonaControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    @MockitoBean
    private PersonaConsultaPuerto consultaPuerto;
    @MockitoBean
    private PersonaComandoPuerto comandoPuerto;
    @MockitoBean
    private LogginRepositoryPuerto logginRepositoryPuerto;
    @MockitoBean
    private PersonaBusquedaPuerto personaBusquedaPuerto;
    @MockitoBean
    private PersonaRestMapeador mapeador;

    private static final String API_BUSQUEDA_AVANZADA = "/api/personas/search";
    private static final String URL_PERSONAS = "/api/personas";
    private static final String URL_PERSONASID = "/api/personas/{id}";
    private static final Long ID = 1L;
    private static final String MENSAJE_PERSONA_NO_ENCONTRA = "Persona no encontrada con el ID ingresado:";
    private static final String MENSAJE_EMAIL_DUPLICADO = "El Email ya esta en uso";

    private void validarPersonaDTO(ResultActions response) throws Exception {
        response
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Juan"))
                .andExpect(jsonPath("$.apellido").value("García"))
                .andExpect(jsonPath("$.email").value("juan.garcia@ceiba.com.co"))
                .andExpect(jsonPath("$.fechaNacimiento").value("2000-01-15"));
    }

    @Test
    @DisplayName("Debe retornar 200 y el JSON de la persona cuando el id existe")
    void debeRetornarPersona_cuandoIdExiste() throws Exception {
        Persona persona = PersonaTestDataBuilder.unaPersona().build();
        PersonaDTO personaDTO = PersonaTestDataBuilder.unaPersona().buildDTO();

        when(consultaPuerto.buscarPersonaPorId(ID)).thenReturn(persona);
        when(mapeador.convertirADTO(persona)).thenReturn(personaDTO);

        ResultActions response = mockMvc.perform(get(URL_PERSONASID, ID));
        response.andExpect(status().isOk());
        validarPersonaDTO(response);

        verify(logginRepositoryPuerto).info(MensajesLogInfra.BUACANDO_PERSONA);
        verify(consultaPuerto).buscarPersonaPorId(ID);
    }

    @Test
    @DisplayName("Debe retornar 201 y el JSON de la persona cuando se crea exitosamente")
    void debeRetornarPersona_cuandoSeCreeExitosamente() throws Exception {
        Persona persona = PersonaTestDataBuilder.unaPersona().build();
        PersonaDTO personaDTO = PersonaTestDataBuilder.unaPersona().buildDTO();

        when(mapeador.convertirAEntidad(any(PersonaDTO.class))).thenReturn(persona);
        when(comandoPuerto.crearPersona(any())).thenReturn(persona);
        when(mapeador.convertirADTO(persona)).thenReturn(personaDTO);

        ResultActions response = mockMvc.perform(post(URL_PERSONAS)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(persona)));
        response.andExpect(status().isCreated());
        validarPersonaDTO(response);

        verify(logginRepositoryPuerto).info(MensajesLogInfra.PERSONA_CREADA);
        verify(comandoPuerto).crearPersona(any());
    }

    @Test
    @DisplayName("Debe retornar 200 y el JSON de la persona cuando se actualiza exitosamente")
    void debeRetornarPersona_cuandoSeActualice() throws Exception {
        PersonaDTO personaDTO = PersonaTestDataBuilder.unaPersona().buildDTO();
        Persona persona = PersonaTestDataBuilder.unaPersona().build();

        when(mapeador.convertirAEntidad(any(PersonaDTO.class))).thenReturn(persona);
        when(comandoPuerto.actualizarPersona(eq(ID), any(Persona.class))).thenReturn(persona);
        when(mapeador.convertirADTO(persona)).thenReturn(personaDTO);

        ResultActions response = mockMvc.perform(put(URL_PERSONASID, ID)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(persona)));
        response.andExpect(status().isOk());
        validarPersonaDTO(response);

        verify(logginRepositoryPuerto).info(MensajesLogInfra.ACTUALIZANDO_PERSONA);
        verify(comandoPuerto).actualizarPersona(eq(ID), any(Persona.class));
    }

    @Test
    @DisplayName("Debe retornar 200 y la lista de JSON de las personas que ya estan creadas")
    void debeRetornarPersonas_cuandoSeListan() throws Exception {
        List<PersonaDTO> listarPersonasDTO = List.of(PersonaTestDataBuilder.unaPersona().buildDTO(),
                                                     PersonaTestDataBuilder.unaPersona().conId(2L).conNombre("Pedro").buildDTO());

        List<Persona> listarPersonas = List.of(PersonaTestDataBuilder.unaPersona().build(),
                                                     PersonaTestDataBuilder.unaPersona().conId(2L).conNombre("Pedro").build());

        when(consultaPuerto.listarPersonas())
                .thenReturn(listarPersonas);
        when(mapeador.convertirADTO(listarPersonas.get(0)))
                .thenReturn(listarPersonasDTO.get(0));
        when(mapeador.convertirADTO(listarPersonas.get(1)))
                .thenReturn(listarPersonasDTO.get(1));

        ResultActions response = mockMvc.perform(get(URL_PERSONAS));
        response.andExpect(jsonPath("$.length()").value(2));

        response.andExpect(jsonPath("$[0].id").value(1));
        response.andExpect(jsonPath("$[0].nombre").value("Juan"));

        response.andExpect(jsonPath("$[1].id").value(2));
        response.andExpect(jsonPath("$[1].nombre").value("Pedro"));

        verify(logginRepositoryPuerto).info(MensajesLogInfra.LISTAR_PERSONA_CONTROLADOR);
        verify(consultaPuerto).listarPersonas();
    }

    @Test
    @DisplayName("Debe retornar 204 cuando se elimine persona exitosamente")
    void debeRetornarSinBody_cuandoEliminePersona() throws Exception {
        doNothing().when(comandoPuerto).eliminarPersona(ID);

        ResultActions response = mockMvc.perform(delete(URL_PERSONASID, ID));
        response.andExpect(status().isNoContent());

        verify(logginRepositoryPuerto).info(MensajesLogInfra.ELIMINANDO_PERSONAS);
        verify(comandoPuerto).eliminarPersona(ID);
    }

    @Test
    @DisplayName("Debe retornar 404 cuando la persona no existe")
    void debeRetornar404_cuandoPersonaNoExiste() throws Exception {
        when(consultaPuerto.buscarPersonaPorId(ID))
                .thenThrow(new DataNotFoundException(MENSAJE_PERSONA_NO_ENCONTRA + ID));

        ResultActions response = mockMvc.perform(get(URL_PERSONASID, ID));
        response.andExpect(status().isNotFound());

        verify(consultaPuerto).buscarPersonaPorId(ID);
    }

    @Test
    @DisplayName("Debe retornar 409 cuando el email ya está en uso al actualizar")
    void debeRetornar409_cuandoEmailDuplicadoEnUpdate() throws Exception {
        PersonaDTO personaDTO = PersonaTestDataBuilder.unaPersona().buildDTO();
        Persona persona = PersonaTestDataBuilder.unaPersona().build();

        when(mapeador.convertirAEntidad(any(PersonaDTO.class)))
                .thenReturn(persona);

        when(comandoPuerto.actualizarPersona(eq(ID), any(Persona.class)))
                .thenThrow(new EmailException(MENSAJE_EMAIL_DUPLICADO));

        ResultActions response = mockMvc.perform(put(URL_PERSONASID, ID)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(personaDTO)));
        response.andExpect(status().isConflict());

        verify(comandoPuerto).actualizarPersona(eq(ID), any(Persona.class));
    }

    @Test
    @DisplayName("Debe retornar 200 y la página de personas cuando la búsqueda avanzada es exitosa")
    void debeRetornarPagina_cuandoBusquedaAvanzadaEsExitosa() throws Exception {
        Persona persona = PersonaTestDataBuilder.unaPersona().build();
        PersonaDTO personaDTO = PersonaTestDataBuilder.unaPersona().buildDTO();
        Page<Persona> pagina = new PageImpl<>(List.of(persona));

        when(personaBusquedaPuerto.busquedaAvanzada(
                any(),
                any(),
                any(),
                any(),
                any(),
                any()))
            .thenReturn(pagina);

        when(mapeador.convertirADTO(persona)).thenReturn(personaDTO);

        ResultActions response = mockMvc.perform(get(API_BUSQUEDA_AVANZADA)
                    .param("nombre", "Juan")
                    .param("apellido", "García")
                    .param("edad", "26")
                    .param("page", "0")
                    .param("size", "2")
                    .param("sort", "apellido"));
                    

        response.andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(1))
                .andExpect(jsonPath("$.content[0].nombre").value("Juan"))
                .andExpect(jsonPath("$.content[0].apellido").value("García"))
                .andExpect(jsonPath("$.content[0].email").value("juan.garcia@ceiba.com.co"))
                .andExpect(jsonPath("$.totalElements").value(1));

        verify(personaBusquedaPuerto).busquedaAvanzada(
                any(),
                any(),
                any(),
                any(),
                any(),
                any());

        verify(logginRepositoryPuerto)
                .info(MensajesLogInfra.BUACANDO_PERSONA);
}
}