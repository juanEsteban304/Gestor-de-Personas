package co.com.ceiba.adnceiba.infrastructure.adapter.in.rest;

import java.util.List;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;

public interface PersonasAPI {

        static final String N_404 = "404";
        static final String N_200 = "200";
        static final String N_201 = "201";
        static final String PETICION_EXITOSA = "Petición exitosa";
        static final String N_400 = "400";
        static final String SOLICITUD_INVALIDA = "Solicitud inválida";
        static final String ERROR_INGRESAR_SOLICITUD = "Error al ingresar la solicitud";
        static final String N_409 = "409";
        static final String CONFLICTO = "Conflicto con la Solicitud";
        static final String CONFLICTO_INGRESAR_SOLICITUD = "Conflicto al ingresar la solicitud";
        static final String N_500 = "500";
        static final String ERROR_INTERNO = "Error Interno";
        static final String ERROR_INTERNO_SERVIDOR = "Error interno del servidor";
        static final String ERROR_500 = """
                        {
                          "error": "Error Interno del Servidor"
                        }
                        """;
        static final String ERROR_400 = """
                        {
                          "error": "Caracteristicas Invalidas"
                        }
                        """;

        // Crear Persona
        @Operation(summary = "Crear una persona", description = "Registra una nueva persona en el sistema.")
        @ApiResponses({
                        @ApiResponse(responseCode = N_201, description = "Persona creada exitosamente", content = @Content(schema = @Schema(implementation = PersonaDTO.class), examples = @ExampleObject(name = PETICION_EXITOSA))),
                        @ApiResponse(responseCode = N_400, description = SOLICITUD_INVALIDA, content = @Content(examples = @ExampleObject(value = ERROR_400, name = ERROR_INGRESAR_SOLICITUD))),
                        @ApiResponse(responseCode = N_409, description = CONFLICTO, content = @Content(examples = @ExampleObject(value = """
                                        {
                                          "error": "El Email ya esta en uso"
                                        }
                                        """, name = CONFLICTO_INGRESAR_SOLICITUD))),
                        @ApiResponse(responseCode = N_500, description = ERROR_INTERNO_SERVIDOR, content = @Content(examples = @ExampleObject(value = ERROR_500, name = ERROR_INTERNO)))
        })
        ResponseEntity<PersonaDTO> crearPersona(@Valid @RequestBody PersonaDTO personaDTO);

        // Listar Persona
        @Operation(summary = "Listar personas", description = "Obtiene la lista completa de personas registradas en el sistema.")
        @ApiResponses({
                        @ApiResponse(responseCode = N_200, description = "Lista de personas obtenida exitosamente", content = @Content(schema = @Schema(implementation = PersonaDTO.class), examples = @ExampleObject(name = PETICION_EXITOSA))),
                        @ApiResponse(responseCode = N_404, description = "Error al Listar Personas", content = @Content(examples = @ExampleObject(value = """
                                        {
                                          "error": "Solicitud de Listar Personas Invalida (URL)"
                                        }
                                        """, name = "Solicitud de Listar Personas Invalida"))),
                        @ApiResponse(responseCode = N_500, description = ERROR_INTERNO_SERVIDOR, content = @Content(examples = @ExampleObject(value = ERROR_500, name = ERROR_INTERNO)))
        })
        ResponseEntity<List<PersonaDTO>> listarPersonas();

        // Buscar Persona por Id
        @Operation(summary = "Buscar persona por ID", description = "Obtiene la información de una persona a partir de su identificador.")
        @ApiResponses({
                        @ApiResponse(responseCode = N_200, description = "Persona encontrada exitosamente", content = @Content(schema = @Schema(implementation = PersonaDTO.class), examples = @ExampleObject(name = PETICION_EXITOSA))),
                        @ApiResponse(responseCode = N_400, description = SOLICITUD_INVALIDA, content = @Content(examples = @ExampleObject(value = """
                                        {
                                          "error": "El ID debe ser un número entero válido"
                                        }
                                        """, name = ERROR_INGRESAR_SOLICITUD))),
                        @ApiResponse(responseCode = N_404, description = "Persona no encontrada", content = @Content(schema = @Schema(implementation = ErrorResponseSwagger.class), examples = @ExampleObject(name = "Persona No Encontrada"))),
                        @ApiResponse(responseCode = N_500, description = ERROR_INTERNO_SERVIDOR, content = @Content(examples = @ExampleObject(value = ERROR_500, name = ERROR_INTERNO)))
        })
        ResponseEntity<PersonaDTO> buscarPersonaPorId(
                        @Parameter(description = "Identificador único de la persona", example = "1") @PathVariable Long id);

        // Actualizar Persona
        @Operation(summary = "Actualizar una persona", description = "Actualiza la información de una persona existente.")
        @ApiResponses({
                        @ApiResponse(responseCode = N_200, description = "Persona actualizada exitosamente", content = @Content(schema = @Schema(implementation = PersonaDTO.class), examples = @ExampleObject(name = PETICION_EXITOSA))),
                        @ApiResponse(responseCode = N_400, description = SOLICITUD_INVALIDA, content = @Content(examples = @ExampleObject(value = ERROR_400, name = ERROR_INGRESAR_SOLICITUD))),
                        @ApiResponse(responseCode = N_404, description = "Persona no encontrada", content = @Content(schema = @Schema(implementation = ErrorResponseSwagger.class), examples = @ExampleObject(name = "Persona No Encontrada"))),
                        @ApiResponse(responseCode = N_409, description = CONFLICTO, content = @Content(examples = @ExampleObject(value = """
                                        {
                                          "error": "El Email ya esta en uso"
                                        }
                                        """, name = CONFLICTO_INGRESAR_SOLICITUD))),
                        @ApiResponse(responseCode = N_500, description = ERROR_INTERNO_SERVIDOR, content = @Content(examples = @ExampleObject(value = ERROR_500, name = ERROR_INTERNO)))
        })
        ResponseEntity<PersonaDTO> actualizarPersona(
                        @Parameter(description = "Identificador único de la persona", example = "1") @PathVariable Long id,
                        @Valid @RequestBody PersonaDTO personaDTO);

        // Eliminar Persona
        @Operation(summary = "Eliminar una persona", description = "Elimina una persona del sistema a partir de su identificador.")
        @ApiResponses({
                        @ApiResponse(responseCode = "204", description = "Persona eliminada exitosamente", content = @Content(examples = @ExampleObject(name = PETICION_EXITOSA))),
                        @ApiResponse(responseCode = N_400, description = SOLICITUD_INVALIDA, content = @Content(examples = @ExampleObject(value = ERROR_400, name = ERROR_INGRESAR_SOLICITUD))),
                        @ApiResponse(responseCode = N_404, description = "Persona no encontrada", content = @Content(schema = @Schema(implementation = ErrorResponseSwagger.class), examples = @ExampleObject(name = "Persona No Encontrada"))),
                        @ApiResponse(responseCode = N_500, description = ERROR_INTERNO_SERVIDOR, content = @Content(examples = @ExampleObject(value = ERROR_500, name = ERROR_INTERNO)))
        })
        ResponseEntity<Void> eliminarPersona(
                        @Parameter(description = "Identificador único de la persona", example = "1") @PathVariable Long id);

        // Busqueda Avanzada
        @Operation(summary = "Búsqueda avanzada de personas", description = "Permite buscar personas aplicando filtros opcionales por nombre, apellido y edad, con soporte de paginación.")
        @ApiResponses({
                        @ApiResponse(responseCode = N_200, description = "Búsqueda realizada exitosamente", content = @Content(schema = @Schema(implementation = PersonaDTO.class), examples = @ExampleObject(name = PETICION_EXITOSA))),
                        @ApiResponse(responseCode = N_400, description = SOLICITUD_INVALIDA, content = @Content(examples = @ExampleObject(value = ERROR_400, name = ERROR_INGRESAR_SOLICITUD))),
                        @ApiResponse(responseCode = N_500, description = ERROR_INTERNO_SERVIDOR, content = @Content(examples = @ExampleObject(value = ERROR_500, name = ERROR_INTERNO)))
        })
        ResponseEntity<Page<PersonaDTO>> busquedaAvanzada(
                        @Parameter(description = "Filtro por nombre de la persona", example = "Juan") @RequestParam(required = false) String nombre,
                        @Parameter(description = "Filtro por apellido de la persona", example = "García") @RequestParam(required = false) String apellido,
                        @Parameter(description = "Filtro por edad", example = "30") @RequestParam(required = false) Integer edad,
                        @ParameterObject Pageable pageable);

}
