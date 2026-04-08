package co.com.ceiba.adnceiba.controller;

import java.util.HashMap;
import java.util.List;// maneja respuestas tipo JSON
import java.util.Map; //200, 201, 400...
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.lang.NonNull;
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

    @PostMapping
    public ResponseEntity<PersonaDTO> crearPersona(@Valid @RequestBody PersonaDTO personaDTO) {//convierte el JSON en objeto JAVA y activa validaciones
        PersonaDTO personaCreada = personaService.crearPersona(personaDTO);// llama al servicio (personaService)
        return new ResponseEntity<>(personaCreada, HttpStatus.CREATED);// devuelve datos creados y estado de http
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)// cuando ocurra una error ejecuta este metodo
    public ResponseEntity<Map<String, String>> handleValidationErrors(
            MethodArgumentNotValidException ex){ //estos son los errores
        
        Map<String, String> errores = new HashMap<>();// se crea un mapa tipo clave valor
        ex.getBindingResult().getFieldErrors().forEach(error ->{ // estos son los detalles de porque fallo los optiene
            errores.put(error.getField(), error.getDefaultMessage());//guarda error en el mapa
        });
        return new ResponseEntity<>(errores, HttpStatus.BAD_REQUEST);//retorna respuesta JSON y http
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
    
}