package co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PersonaEntidadTest {

    private static final Long ID = 1L;
    private static final String NOMBRE = "Juan";
    private static final String APELLIDO = "Garcia";
    private static final String EMAIL = "juan@ceiba.com";
    private static final LocalDate FECHA_NACIMIENTO = LocalDate.of(2000, 1, 1);

    private void validarPersona(PersonaEntidad entidad) {
        assertEquals(ID, entidad.getId());
        assertEquals(NOMBRE, entidad.getNombre());
        assertEquals(APELLIDO, entidad.getApellido());
        assertEquals(EMAIL, entidad.getEmail());
        assertEquals(FECHA_NACIMIENTO, entidad.getFechaNacimiento());
}
    @Test
    @DisplayName("Debe asignar y retornar correctamente todos los atributos")
    void debeAsignarYRetornarTodosLosAtributos() {
        PersonaEntidad entidad = new PersonaEntidad();

       entidad.setId(ID);
        entidad.setNombre(NOMBRE);
        entidad.setApellido(APELLIDO);
        entidad.setEmail(EMAIL);
        entidad.setFechaNacimiento(FECHA_NACIMIENTO);

        validarPersona(entidad);
    }

    @Test
    @DisplayName("Debe crear entidad usando constructor con parámetros")
    void debeCrearEntidadConConstructorCompleto() {
        PersonaEntidad entidad = new PersonaEntidad(ID,NOMBRE,APELLIDO,EMAIL,FECHA_NACIMIENTO);

        validarPersona(entidad);
    }
}