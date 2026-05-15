package co.com.ceiba.adnceiba;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import co.com.ceiba.adnceiba.controller.PersonaController;
import co.com.ceiba.adnceiba.service.PersonaService;

@SpringBootTest
class AdnceibaApplicationSmokeTest {

    @Autowired
    private PersonaController personaController;

    @Autowired
    private PersonaService personaService;

    @Test
    @DisplayName("El contexto de Spring debe cargar correctamente")
    void elContextoDebeCargaCorrectamente() {
        
        assertNotNull(personaController);
        assertNotNull(personaService);
    }
}