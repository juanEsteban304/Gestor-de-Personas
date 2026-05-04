package co.com.ceiba.adnceiba.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.ceiba.adnceiba.dto.PersonaDTO;
import co.com.ceiba.adnceiba.service.PersonaServicioPuerto;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/personas")
@Validated
public class PersonaController {

    private final PersonaServicioPuerto personaService;

    //inyectamos el servicio de personaService
    public PersonaController(PersonaServicioPuerto personaService) {
        this.personaService = personaService;
    }

    @PostMapping
    public ResponseEntity<PersonaDTO> crearPersona(@Valid @RequestBody PersonaDTO personaDTO) {
        PersonaDTO personaCreada = personaService.crearPersona(personaDTO);
        return new ResponseEntity<>(personaCreada, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<PersonaDTO>> listarPersonas() {
        List<PersonaDTO> personas = personaService.listarPersonas();
        return new ResponseEntity<>(personas, HttpStatus.OK);
    }

    @GetMapping ("/{id}")
    public ResponseEntity<PersonaDTO> buscarPersonaPorId(@PathVariable @NonNull Long id){
        PersonaDTO persona = personaService.buscarPersonaPorId(id);
        return ResponseEntity.ok(persona);
    }
    
    @PutMapping ("/{id}")
    public ResponseEntity<PersonaDTO> actualizarPersona(@PathVariable @NonNull Long id, @Valid @RequestBody PersonaDTO personaDTO){
        PersonaDTO personaActualizada = personaService.actualizarPersona(id, personaDTO);
        return ResponseEntity.ok(personaActualizada);
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> eliminarPersona(@PathVariable @NonNull Long id){
        personaService.eliminarPersona(id);
        return ResponseEntity.noContent().build();
    }
}