package co.com.ceiba.adnceiba.controller;

import java.util.List;

import org.springframework.http.HttpStatus;// maneja respuestas tipo JSON
import org.springframework.http.ResponseEntity; //200, 201, 400...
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
import co.com.ceiba.adnceiba.service.PersonaService;
import jakarta.validation.Valid;
//import jakarta.validation.ConstraintViolationException;S

@RestController
@RequestMapping("/api/personas")
@Validated
public class PersonaController {

    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;// inyectamos el serivicio de personaService
    }

    //Crear persona
    @PostMapping
    public ResponseEntity<PersonaDTO> crearPersona(@Valid @RequestBody PersonaDTO personaDTO) {//convierte el JSON en objeto JAVA y activa validaciones
        PersonaDTO personaCreada = personaService.crearPersona(personaDTO);// llama al servicio (personaService)
        return new ResponseEntity<>(personaCreada, HttpStatus.CREATED);// devuelve datos creados y estado de http
    }

    //Hacer listado de personas
    @GetMapping
    public ResponseEntity<List<PersonaDTO>> listarPersonas() {
        List<PersonaDTO> personas = personaService.listarPersonas();
        return new ResponseEntity<>(personas, HttpStatus.OK);
    }

    //Buscar persona por id
    @GetMapping ("/{id}")
    public ResponseEntity<PersonaDTO> buscarPersonaPorId(@PathVariable @NonNull Long id){
        PersonaDTO persona = personaService.buscarPersonaPorId(id);
        return ResponseEntity.ok(persona);
    }
    
    // Actualizar persona
    @PutMapping ("/{id}")
    public ResponseEntity<PersonaDTO> actualizarPersona(@PathVariable @NonNull Long id, @Valid @RequestBody PersonaDTO personaDTO){
        PersonaDTO personaActualizada = personaService.actualizarPersona(id, personaDTO);
        return ResponseEntity.ok(personaActualizada);

    }

     //Eliminar Persona
    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> eliminarPersona(@PathVariable @NonNull Long id){
        personaService.eliminarPersona(id);
        return ResponseEntity.noContent().build();
    }
}