package co.com.ceiba.adnceiba.infrastructure.adapter.in.rest;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.in.PersonaBusquedaPuerto;
import co.com.ceiba.adnceiba.domain.port.in.PersonaComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.in.PersonaConsultaPuerto;
import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;
import co.com.ceiba.adnceiba.infrastructure.utilidades.MensajesLogInfra;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/personas")
@Tag(
    name="Gestión de Personas",
    description= "Permite realizar operaciones CRUD y busquedas avanzadas de personas")
public class PersonaController {

    private static final String N_404 = "404";
    private static final String N_200 = "200";
    private static final String N_201 = "201";
    private static final String PETICION_EXITOSA = "Petición exitosa";
    private static final String N_400 = "400";
    private static final String SOLICITUD_INVALIDA = "Solicitud inválida";
    private static final String ERROR_INGRESAR_SOLICITUD = "Error al ingresar la solicitud";
    private static final String N_409 = "409";
    private static final String CONFLICTO = "Conflicto con la Solicitud";
    private static final String CONFLICTO_INGRESAR_SOLICITUD = "Conflicto al ingresar la solicitud";
    private static final String N_500 = "500";
    private static final String ERROR_INTERNO = "Error Interno";
    private static final String ERROR_INTERNO_SERVIDOR = "Error interno del servidor";
    private static final String ERROR_500 = """
    {
      "error": "Error Interno del Servidor"
    }
    """;
    private static final String ERROR_400 = """
    {
      "error": "Caracteristicas Invalidas"
    }
    """;
    private final PersonaConsultaPuerto consultaService;  
    private final PersonaComandoPuerto comandoService;    
    private final PersonaRestMapeador mapeador;
    private final PersonaBusquedaPuerto busquedaService;
    private final LogginRepositoryPuerto logginRepositoryPuerto;

    public PersonaController(PersonaConsultaPuerto consultaService,
                              PersonaComandoPuerto comandoService,
                              PersonaRestMapeador mapeador,
                              PersonaBusquedaPuerto busquedaService,
                              LogginRepositoryPuerto loggingRepositoryPuerto) {
        this.consultaService = consultaService;
        this.comandoService = comandoService;
        this.mapeador = mapeador;
        this.busquedaService = busquedaService;
        this.logginRepositoryPuerto = loggingRepositoryPuerto;
    }

    @Operation(
        summary = "Crear una persona",
        description = "Registra una nueva persona en el sistema.")
    @ApiResponses({
        @ApiResponse(
            responseCode = N_201,
            description = "Persona creada exitosamente",
            content = @Content(schema = @Schema(implementation = PersonaDTO.class),
                examples = @ExampleObject(
                    name = PETICION_EXITOSA))),
        @ApiResponse(
            responseCode = N_400,
            description = SOLICITUD_INVALIDA,
            content = @Content(
            examples = @ExampleObject(
                value = ERROR_400,
                name = ERROR_INGRESAR_SOLICITUD))),
        @ApiResponse(
            responseCode = N_409,
            description = CONFLICTO,
            content = @Content(
            examples = @ExampleObject(
            value = """
                {
                  "error": "El Email ya esta en uso"
                }
                """,
            name = CONFLICTO_INGRESAR_SOLICITUD))),
        @ApiResponse(
            responseCode = N_500,
            description = ERROR_INTERNO_SERVIDOR,
            content = @Content(
            examples = @ExampleObject(
            value = ERROR_500,
            name = ERROR_INTERNO)))
    })

    @PostMapping
    public ResponseEntity<PersonaDTO> crearPersona(@Valid @RequestBody PersonaDTO personaDTO) {
        logginRepositoryPuerto.info(MensajesLogInfra.CREANDO_PERSONA);
        Persona creada = comandoService.crearPersona(mapeador.convertirAEntidad(personaDTO));
        logginRepositoryPuerto.info(MensajesLogInfra.PERSONA_CREADA);
        return new ResponseEntity<>(mapeador.convertirADTO(creada), HttpStatus.CREATED);
    }

    @Operation(
        summary = "Listar personas",
        description = "Obtiene la lista completa de personas registradas en el sistema.")
    @ApiResponses({
        @ApiResponse(
            responseCode = N_200,
            description = "Lista de personas obtenida exitosamente",
            content = @Content(schema = @Schema(implementation = PersonaDTO.class),
            examples = @ExampleObject(
                name = PETICION_EXITOSA))),
        @ApiResponse(
            responseCode = N_404,
            description = "Error al Listar Personas",
            content = @Content(
            examples = @ExampleObject(
                value = """
                {
                  "error": "Solicitud de Listar Personas Invalida (URL)"
                }
                """,
                name = "Solicitud de Listar Personas Invalida"))),
        @ApiResponse(
            responseCode = N_500,
            description = ERROR_INTERNO_SERVIDOR,
            content = @Content(
                examples = @ExampleObject(
                    value = ERROR_500,
                    name = ERROR_INTERNO)))
    })

    @GetMapping
    public ResponseEntity<List<PersonaDTO>> listarPersonas() {
        logginRepositoryPuerto.info(MensajesLogInfra.LISTAR_PERSONA_CONTROLADOR);
        return ResponseEntity.ok(consultaService.listarPersonas().stream().map(mapeador::convertirADTO).toList());
    }

    @Operation(
    summary = "Buscar persona por ID",
    description = "Obtiene la información de una persona a partir de su identificador.")
    @ApiResponses({
        @ApiResponse(
            responseCode = N_200,
            description = "Persona encontrada exitosamente",
            content = @Content(
            schema = @Schema(implementation = PersonaDTO.class),
            examples = @ExampleObject(
                name = PETICION_EXITOSA))),
        @ApiResponse(
            responseCode = N_400,
            description = SOLICITUD_INVALIDA,
            content = @Content(
            examples = @ExampleObject(
            value = """
                {
                  "error": "El ID debe ser un número entero válido"
                }
                """,
            name = ERROR_INGRESAR_SOLICITUD))),
        @ApiResponse(
            responseCode = N_404,
            description = "Persona no encontrada",
            content = @Content(
            schema = @Schema(implementation = ErrorResponseSwagger.class),
            examples = @ExampleObject(
                name = "Persona No Encontrada"))),
        @ApiResponse(
            responseCode = N_500,
            description = ERROR_INTERNO_SERVIDOR,
            content = @Content(
            examples = @ExampleObject(
                value = ERROR_500,
                name = ERROR_INTERNO)))
    })

    @GetMapping("/{id}")
    public ResponseEntity<PersonaDTO> buscarPersonaPorId(@Parameter(description = "Identificador único de la persona",
                                                                    example = "1")@PathVariable Long id) {
        logginRepositoryPuerto.info(MensajesLogInfra.BUACANDO_PERSONA);
        return ResponseEntity.ok(mapeador.convertirADTO(consultaService.buscarPersonaPorId(id)));
    }

    @Operation(
    summary = "Actualizar una persona",
    description = "Actualiza la información de una persona existente.")
    @ApiResponses({
        @ApiResponse(
            responseCode = N_200,
            description = "Persona actualizada exitosamente",
            content = @Content(schema = @Schema(implementation = PersonaDTO.class),
                examples = @ExampleObject(
                name = PETICION_EXITOSA))),
        @ApiResponse(
            responseCode = N_400,
            description = SOLICITUD_INVALIDA,
            content = @Content(
            examples = @ExampleObject(
                value = ERROR_400,
                name = ERROR_INGRESAR_SOLICITUD))),
        @ApiResponse(
            responseCode = N_404,
            description = "Persona no encontrada",
            content = @Content(
            schema = @Schema(implementation = ErrorResponseSwagger.class),
            examples = @ExampleObject(
                name = "Persona No Encontrada"))),
        @ApiResponse(
            responseCode = N_409,
            description = CONFLICTO,
            content = @Content(
            examples = @ExampleObject(
            value = """
                {
                  "error": "El Email ya esta en uso"
                }
                """,
            name = CONFLICTO_INGRESAR_SOLICITUD))),
        @ApiResponse(
            responseCode = N_500,
            description = ERROR_INTERNO_SERVIDOR,
            content = @Content(
            examples = @ExampleObject(
                value = ERROR_500,
                name = ERROR_INTERNO)))
    })

    @PutMapping("/{id}")
    public ResponseEntity<PersonaDTO> actualizarPersona(@Parameter(description = "Identificador único de la persona",
                                                                   example = "1")
                                                        @PathVariable Long id,
                                                        @Valid @RequestBody PersonaDTO personaDTO) {
        logginRepositoryPuerto.info(MensajesLogInfra.ACTUALIZANDO_PERSONA);
        Persona actualizada = comandoService.actualizarPersona(id, mapeador.convertirAEntidad(personaDTO));
        logginRepositoryPuerto.info(MensajesLogInfra.PERSONA_ACTUALIZADA);
        return ResponseEntity.ok(mapeador.convertirADTO(actualizada));
    }

    @Operation(
    summary = "Eliminar una persona",
    description = "Elimina una persona del sistema a partir de su identificador.")
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Persona eliminada exitosamente",
            content = @Content(
                examples = @ExampleObject(
                name = PETICION_EXITOSA))),
        @ApiResponse(
            responseCode = N_400,
            description = SOLICITUD_INVALIDA,
            content = @Content(
            examples = @ExampleObject(
                value = ERROR_400,
                name = ERROR_INGRESAR_SOLICITUD))),
        @ApiResponse(
            responseCode = N_404,
            description = "Persona no encontrada",
            content = @Content(
            schema = @Schema(implementation = ErrorResponseSwagger.class),
            examples = @ExampleObject(
                name = "Persona No Encontrada"))),
        @ApiResponse(
            responseCode = N_500,
            description = ERROR_INTERNO_SERVIDOR,
            content = @Content(
            examples = @ExampleObject(
                value = ERROR_500,
                name = ERROR_INTERNO)))
    })

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPersona(@Parameter(description = "Identificador único de la persona",
                                                           example = "1")@PathVariable Long id) {
        logginRepositoryPuerto.info(MensajesLogInfra.ELIMINANDO_PERSONAS);
        comandoService.eliminarPersona(id);
        logginRepositoryPuerto.info(MensajesLogInfra.PERSONA_ELIMINADA);
        return ResponseEntity.noContent().build();
    }

    @Operation(
    summary = "Búsqueda avanzada de personas",
    description = "Permite buscar personas aplicando filtros opcionales por nombre, apellido y edad, con soporte de paginación.")
    @ApiResponses({
        @ApiResponse(
            responseCode = N_200,
            description = "Búsqueda realizada exitosamente",
            content = @Content(schema = @Schema(implementation = PersonaDTO.class),
            examples = @ExampleObject(
                name = PETICION_EXITOSA))),
        @ApiResponse(
            responseCode = N_400,
            description = SOLICITUD_INVALIDA,
            content = @Content(
            examples = @ExampleObject(
                value = ERROR_400,
                name = ERROR_INGRESAR_SOLICITUD))),
        @ApiResponse(
            responseCode = N_500,
            description = ERROR_INTERNO_SERVIDOR,
            content = @Content(
            examples = @ExampleObject(
                value = ERROR_500,
                name = ERROR_INTERNO)))
    })
    @GetMapping("/search")
    public ResponseEntity<Page<PersonaDTO>> busquedaAvanzada(
            @Parameter(description = "Filtro por nombre de la persona",example = "Juan")
            @RequestParam(required = false) String nombre,
            @Parameter(description = "Filtro por apellido de la persona",example = "García")
            @RequestParam(required = false) String apellido,
            @Parameter(description = "Filtro por edad",example = "30")
            @RequestParam(required = false) Integer edad,
            @Parameter(description = "Información de paginación (page, size y sort)")
            Pageable pageable) {
        
        logginRepositoryPuerto.info(MensajesLogInfra.BUACANDO_PERSONA);

        Page<PersonaDTO> resultado = busquedaService
            .busquedaAvanzada(nombre, apellido, edad, pageable)
            .map(mapeador::convertirADTO);

        return ResponseEntity.ok(resultado);
    }
}