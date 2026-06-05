package co.com.ceiba.adnceiba.infrastructure.adapter.in.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.ceiba.adnceiba.domain.model.Persona;
import co.com.ceiba.adnceiba.domain.port.in.PersonaComandoPuerto;
import co.com.ceiba.adnceiba.domain.port.in.PersonaConsultaPuerto;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    private final PersonaConsultaPuerto consultaService;  // ← GET endpoints
    private final PersonaComandoPuerto comandoService;    // ← POST, PUT, DELETE endpoints
    private final PersonaRestMapeador mapeador;

    public PersonaController(PersonaConsultaPuerto consultaService,
                              PersonaComandoPuerto comandoService,
                              PersonaRestMapeador mapeador) {
        this.consultaService = consultaService;
        this.comandoService = comandoService;
        this.mapeador = mapeador;
    }

    @PostMapping
    public ResponseEntity<PersonaDTO> crearPersona(@Valid @RequestBody PersonaDTO personaDTO) {
        Persona creada = comandoService.crearPersona(mapeador.convertirAEntidad(personaDTO));
        return new ResponseEntity<>(mapeador.convertirADTO(creada), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<PersonaDTO>> listarPersonas() {
        return ResponseEntity.ok(consultaService.listarPersonas().stream().map(mapeador::convertirADTO).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonaDTO> buscarPersonaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(mapeador.convertirADTO(consultaService.buscarPersonaPorId(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonaDTO> actualizarPersona(@PathVariable Long id,
                                                        @Valid @RequestBody PersonaDTO personaDTO) {
        Persona actualizada = comandoService.actualizarPersona(id, mapeador.convertirAEntidad(personaDTO));
        return ResponseEntity.ok(mapeador.convertirADTO(actualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPersona(@PathVariable Long id) {
        comandoService.eliminarPersona(id);
        return ResponseEntity.noContent().build();
    }
}