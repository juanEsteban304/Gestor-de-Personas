package co.com.ceiba.adnceiba.controller;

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

import co.com.ceiba.adnceiba.dto.PersonaDTO;
import co.com.ceiba.adnceiba.exception.DataNotFoundException;
import co.com.ceiba.adnceiba.exception.EmailException;
import co.com.ceiba.adnceiba.service.PersonaService;
import co.com.ceiba.adnceiba.testdatabuilder.PersonaTestDataBuilder;

@WebMvcTest(PersonaController.class)
class PersonaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PersonaService personaService;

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
        PersonaDTO persona = PersonaTestDataBuilder.unaPersona().buildDTO();

        when(personaService.buscarPersonaPorId(ID)).thenReturn(persona);

        ResultActions response = mockMvc.perform(get(URL_PERSONASID, ID));
        response.andExpect(status().isOk());
        validarPersonaDTO(response);

        verify(personaService).buscarPersonaPorId(ID);
    }

    @SuppressWarnings("null")
    @Test
    @DisplayName("Debe retornar 201 y el JSON de la persona cuando se crea exitosamente")
    void debeRetornarPersona_cuandoSeCreeExitosamente() throws Exception {
        PersonaDTO persona = PersonaTestDataBuilder.unaPersona().buildDTO();

        when(personaService.crearPersona(any())).thenReturn(persona);

        ResultActions response = mockMvc.perform(post(URL_PERSONAS)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(persona)));
        response.andExpect(status().isCreated());
        validarPersonaDTO(response);

        verify(personaService).crearPersona(any(PersonaDTO.class));
    }

    @SuppressWarnings("null")
    @Test
    @DisplayName("Debe retornar 200 y el JSON de la persona cuando se actualiza exitosamente")
    void debeRetornarPersona_cuandoSeActualice() throws Exception {
        PersonaDTO persona = PersonaTestDataBuilder.unaPersona().buildDTO();

        when(personaService.actualizarPersona(eq(ID), any(PersonaDTO.class))).thenReturn(persona);

        ResultActions response = mockMvc.perform(put(URL_PERSONASID, ID)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(persona)));
        response.andExpect(status().isOk());
        validarPersonaDTO(response);

        verify(personaService).actualizarPersona(eq(ID), any(PersonaDTO.class));
    }

    @Test
    @DisplayName("Debe retornar 200 y la lista de JSON de las personas que ya estan creadas")
    void debeRetornarPersonas_cuandoSeListan() throws Exception {
        List<PersonaDTO> ListarPersonas = List.of(PersonaTestDataBuilder.unaPersona().buildDTO(),
                PersonaTestDataBuilder.unaPersona().conId(2L).conNombre("Pedro").buildDTO());

        when(personaService.listarPersonas()).thenReturn(ListarPersonas);

        ResultActions response = mockMvc.perform(get(URL_PERSONAS));
        response.andExpect(jsonPath("$.length()").value(2));

        response.andExpect(jsonPath("$[0].id").value(1));
        response.andExpect(jsonPath("$[0].nombre").value("Juan"));

        response.andExpect(jsonPath("$[1].id").value(2));
        response.andExpect(jsonPath("$[1].nombre").value("Pedro"));

        verify(personaService).listarPersonas();
    }

    @Test
    @DisplayName("Debe retornar 204 cuando se elimine persona exitosamente")
    void debeRetornarSinBody_cuandoEliminePersona() throws Exception {
        doNothing().when(personaService).eliminarPersona(ID);

        ResultActions response = mockMvc.perform(delete(URL_PERSONASID, ID));
        response.andExpect(status().isNoContent());

        verify(personaService).eliminarPersona(ID);
    }

    @Test
    @DisplayName("Debe retornar 404 cuando la persona no existe")
    void debeRetornar404_cuandoPersonaNoExiste() throws Exception {
        when(personaService.buscarPersonaPorId(ID))
                .thenThrow(new DataNotFoundException(MENSAJE_PERSONA_NO_ENCONTRA + ID));

        ResultActions response = mockMvc.perform(get(URL_PERSONASID, ID));
        response.andExpect(status().isNotFound());

        verify(personaService).buscarPersonaPorId(ID);
    }

    @SuppressWarnings("null")
    @Test
    @DisplayName("Debe retornar 409 cuando el email ya está en uso al actualizar")
    void debeRetornar409_cuandoEmailDuplicadoEnUpdate() throws Exception {
        PersonaDTO persona = PersonaTestDataBuilder.unaPersona().buildDTO();

        when(personaService.actualizarPersona(eq(ID), any(PersonaDTO.class)))
                .thenThrow(new EmailException(MENSAJE_EMAIL_DUPLICADO));

        ResultActions response = mockMvc.perform(put(URL_PERSONASID, ID)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(persona)));
        response.andExpect(status().isConflict());

        verify(personaService).actualizarPersona(eq(ID), any(PersonaDTO.class));
    }
}