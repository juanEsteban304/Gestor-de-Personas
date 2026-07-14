package co.com.ceiba.adnceiba.infrastructure.adapter.in.rest;

import java.util.List;

import org.springdoc.core.annotations.ParameterObject;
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
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/personas")
@Tag(
    name="Gestión de Personas",
    description= "Permite realizar operaciones CRUD y busquedas avanzadas de personas")
public class PersonaController implements PersonasAPI {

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
    //listo
    @PostMapping
    @Override
    public ResponseEntity<PersonaDTO> crearPersona(@Valid @RequestBody PersonaDTO personaDTO) {
        logginRepositoryPuerto.info(MensajesLogInfra.CREANDO_PERSONA);
        Persona creada = comandoService.crearPersona(mapeador.convertirAEntidad(personaDTO));
        logginRepositoryPuerto.info(MensajesLogInfra.PERSONA_CREADA);
        return new ResponseEntity<>(mapeador.convertirADTO(creada), HttpStatus.CREATED);
    }
    //listo
    @GetMapping
    @Override
    public ResponseEntity<List<PersonaDTO>> listarPersonas() {
        logginRepositoryPuerto.info(MensajesLogInfra.LISTAR_PERSONA_CONTROLADOR);
        return ResponseEntity.ok(consultaService.listarPersonas().stream().map(mapeador::convertirADTO).toList());
    }
    //listo
    @GetMapping("/{id}")
    @Override
    public ResponseEntity<PersonaDTO> buscarPersonaPorId(@Parameter(description = "Identificador único de la persona",
                                                                    example = "1")@PathVariable Long id) {
        logginRepositoryPuerto.info(MensajesLogInfra.BUACANDO_PERSONA);
        return ResponseEntity.ok(mapeador.convertirADTO(consultaService.buscarPersonaPorId(id)));
    }
    //listo
    @PutMapping("/{id}")
    @Override
    public ResponseEntity<PersonaDTO> actualizarPersona(@Parameter(description = "Identificador único de la persona",
                                                                   example = "1")
                                                        @PathVariable Long id,
                                                        @Valid @RequestBody PersonaDTO personaDTO) {
        logginRepositoryPuerto.info(MensajesLogInfra.ACTUALIZANDO_PERSONA);
        Persona actualizada = comandoService.actualizarPersona(id, mapeador.convertirAEntidad(personaDTO));
        logginRepositoryPuerto.info(MensajesLogInfra.PERSONA_ACTUALIZADA);
        return ResponseEntity.ok(mapeador.convertirADTO(actualizada));
    }
    //listo
    @DeleteMapping("/{id}")
    @Override
    public ResponseEntity<Void> eliminarPersona(@Parameter(description = "Identificador único de la persona",
                                                           example = "1")@PathVariable Long id) {
        logginRepositoryPuerto.info(MensajesLogInfra.ELIMINANDO_PERSONAS);
        comandoService.eliminarPersona(id);
        logginRepositoryPuerto.info(MensajesLogInfra.PERSONA_ELIMINADA);
        return ResponseEntity.noContent().build();
    }
    //listo
    @GetMapping("/search")
    @Override
    public ResponseEntity<Page<PersonaDTO>> busquedaAvanzada(
            @Parameter(description = "Filtro por nombre de la persona",example = "Juan")
            @RequestParam(required = false) String nombre,
            @Parameter(description = "Filtro por apellido de la persona",example = "García")
            @RequestParam(required = false) String apellido,
            @Parameter(description = "Filtro por edad",example = "30")
            @RequestParam(required = false) Integer edad,
            @ParameterObject Pageable pageable) {
        
        logginRepositoryPuerto.info(MensajesLogInfra.BUACANDO_PERSONA);

        Page<PersonaDTO> resultado = busquedaService
            .busquedaAvanzada(nombre, apellido, edad, pageable)
            .map(mapeador::convertirADTO);

        return ResponseEntity.ok(resultado);
    }
}