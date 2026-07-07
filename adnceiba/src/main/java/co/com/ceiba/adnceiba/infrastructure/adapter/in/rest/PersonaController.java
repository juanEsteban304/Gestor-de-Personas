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
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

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

    @PostMapping
    public ResponseEntity<PersonaDTO> crearPersona(@Valid @RequestBody PersonaDTO personaDTO) {
        logginRepositoryPuerto.info(MensajesLogInfra.CREANDO_PERSONA);
        Persona creada = comandoService.crearPersona(mapeador.convertirAEntidad(personaDTO));
        logginRepositoryPuerto.info(MensajesLogInfra.PERSONA_CREADA);
        return new ResponseEntity<>(mapeador.convertirADTO(creada), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<PersonaDTO>> listarPersonas() {
        logginRepositoryPuerto.info(MensajesLogInfra.LISTAR_PERSONA);
        return ResponseEntity.ok(consultaService.listarPersonas().stream().map(mapeador::convertirADTO).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonaDTO> buscarPersonaPorId(@PathVariable Long id) {
        logginRepositoryPuerto.info(MensajesLogInfra.BUACANDO_PERSONA);
        return ResponseEntity.ok(mapeador.convertirADTO(consultaService.buscarPersonaPorId(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonaDTO> actualizarPersona(@PathVariable Long id,
                                                        @Valid @RequestBody PersonaDTO personaDTO) {
        logginRepositoryPuerto.info(MensajesLogInfra.ACTUALIZANDO_PERSONA);
        Persona actualizada = comandoService.actualizarPersona(id, mapeador.convertirAEntidad(personaDTO));
        logginRepositoryPuerto.info(MensajesLogInfra.PERSONA_ACTUALIZADA);
        return ResponseEntity.ok(mapeador.convertirADTO(actualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPersona(@PathVariable Long id) {
        logginRepositoryPuerto.info(MensajesLogInfra.ELIMINANDO_PERSONAS);
        comandoService.eliminarPersona(id);
        logginRepositoryPuerto.info(MensajesLogInfra.PERSONA_ELIMINADA);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<Page<PersonaDTO>> busquedaAvanzada(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String apellido,
            @RequestParam(required = false) Integer edad,
            Pageable pageable) {
        
        logginRepositoryPuerto.info(MensajesLogInfra.BUACANDO_PERSONA);

        Page<PersonaDTO> resultado = busquedaService
            .busquedaAvanzada(nombre, apellido, edad, pageable)
            .map(mapeador::convertirADTO);

        return ResponseEntity.ok(resultado);
    }
}