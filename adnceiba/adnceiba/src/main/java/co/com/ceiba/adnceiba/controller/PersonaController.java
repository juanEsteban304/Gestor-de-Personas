package co.com.ceiba.adnceiba.controller;

import java.util.HashMap;
import java.util.Map;// maneja respuestas tipo JSON

import org.springframework.http.HttpStatus; //200, 201, 400...
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.ceiba.adnceiba.dto.PersonaDTO;
import co.com.ceiba.adnceiba.service.PersonaService;
import jakarta.validation.Valid;
//import jakarta.validation.ConstraintViolationException;

@RestController
@RequestMapping("/api/personas")
@Validated
public class PersonaController {

    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;// inyectamos el serivicio de personaService
    }

    @PostMapping
    public ResponseEntity<PersonaDTO> crearPersona(@Valid @RequestBody PersonaDTO personaDTO) {//convierte el JSON en objeto JAVA y activa validaciones
        PersonaDTO personaCreada = personaService.crearPersona(personaDTO);// llama al servicio (personaService)
        return new ResponseEntity<>(personaCreada, HttpStatus.CREATED);// devuelve datos creados y estado de http
    }

    //Manejo de errores
   /* @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, String>> handleConstraintViolation(
        ConstraintViolationException ex){
    Map<String, String> errores = new HashMap<>();//crea un JSON tipo mensaje
    ex.getConstraintViolations().forEach(violation ->{
        errores.put(
            violation.getPropertyPath().toString(),
            violation.getMessage()
        );
    });
    return new ResponseEntity<>(errores, HttpStatus.BAD_REQUEST);
        }*/

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(
            MethodArgumentNotValidException ex){
        
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->{
            errores.put(error.getField(), error.getDefaultMessage());
        });
        return new ResponseEntity<>(errores, HttpStatus.BAD_REQUEST);
        }
}