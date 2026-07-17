package co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.domain.Specification;

import co.com.ceiba.adnceiba.domain.model.PersonaBusquedaAvanzada;
import static co.com.ceiba.adnceiba.testdatabuilder.PersonaBusquedaAvanzadaTestDataBuilder.unaPersonaBusquedaAvanzada;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ExtendWith(MockitoExtension.class)
public class PersonaSpecificationTest {
    
    @Mock
    private Root<PersonaEntidad> root;
    @Mock
    private CriteriaQuery<?> query;
    @Mock
    private CriteriaBuilder builder;
    @Mock
    private Predicate predicate;
    @Mock
    private Expression<String> expression;
    @Mock
    private Path<Object> path;
    @Mock
    private Path<LocalDate> fechaNacimientoPath;
    private static final Integer EDAD = 20;

    @SuppressWarnings({"null","unchecked"})
    @Test
    @DisplayName("Debe construir la especificación cuando solo se envía el nombre")
    void debeConstruirSpecification_CuandoSoloEnvieNombre() {
        PersonaBusquedaAvanzada busqueda = unaPersonaBusquedaAvanzada()
                .conApellido(null)
                .conFechaInicial(null)
                .conFechaFinal(null)
                .build();

        when(root.get("nombre")).thenReturn(path);
        when(builder.lower(any(Expression.class))).thenReturn(expression);
        when(builder.like(expression, "%" + busqueda.getNombre().toLowerCase() + "%")).thenReturn(predicate);
        when(builder.and((Predicate[]) any(Predicate[].class))).thenReturn(predicate);

        Specification<PersonaEntidad> specification = PersonaSpecification.busquedaAvanzada(busqueda);

        specification.toPredicate(root, query, builder);

        verify(root).get("nombre");
        verify(builder).lower(any(Expression.class));
        verify(builder).like(expression,"%" + busqueda.getNombre().toLowerCase() + "%");
        verify(builder).and((Predicate[]) any(Predicate[].class));
    }

    @SuppressWarnings({"null","unchecked"})
    @Test
    @DisplayName("Debe construir la especificación cuando solo se envía el apellido")
    void debeConstruirSpecification_CuandoSoloEnvieApellido() {
        PersonaBusquedaAvanzada busqueda = unaPersonaBusquedaAvanzada()
                .conNombre(null)
                .conFechaInicial(null)
                .conFechaFinal(null)
                .build();

        when(root.get("apellido")).thenReturn(path);
        when(builder.lower(any(Expression.class))).thenReturn(expression);
        when(builder.like(expression, "%" + busqueda.getApellido().toLowerCase() + "%")).thenReturn(predicate);
        when(builder.and((Predicate[]) any(Predicate[].class))).thenReturn(predicate);

        Specification<PersonaEntidad> specification = PersonaSpecification.busquedaAvanzada(busqueda);

        specification.toPredicate(root, query, builder);

        verify(root).get("apellido");
        verify(builder).lower(any(Expression.class));
        verify(builder).like(expression,"%" + busqueda.getApellido().toLowerCase() + "%");
        verify(builder).and((Predicate[]) any(Predicate[].class));
    }

    @SuppressWarnings({"null","unchecked"})
    @Test
    @DisplayName("Debe construir la especificación cuando solo se envía la edad")
    void debeConstruirSpecification_CuandoSoloEnvieEdad() {

        LocalDate fechaActual = LocalDate.now();
        int anoNacimiento = fechaActual.getYear() - EDAD;
        LocalDate fechaInicial = LocalDate.of(anoNacimiento -1, fechaActual.getMonthValue(), fechaActual.getDayOfMonth());
        LocalDate fechaFinal = LocalDate.of(anoNacimiento, fechaActual.getMonthValue(), fechaActual.getDayOfMonth());
        PersonaBusquedaAvanzada busqueda = unaPersonaBusquedaAvanzada()
                .conApellido(null)
                .conNombre(null)
                .conFechaInicial(fechaInicial)
                .conFechaFinal(fechaFinal)
                .build();

        when(root.get("fechaNacimiento")).thenReturn((Path) fechaNacimientoPath);
        when(builder.between(fechaNacimientoPath, fechaInicial, fechaFinal)).thenReturn(predicate);
        when(builder.and(any(Predicate[].class))).thenReturn(predicate);

        Specification<PersonaEntidad> specification = PersonaSpecification.busquedaAvanzada(busqueda);

        Predicate resultado = specification.toPredicate(root, query, builder);

        assertEquals(predicate, resultado);
        verify(root).get("fechaNacimiento");
        verify(builder).between(fechaNacimientoPath, fechaInicial, fechaFinal);
        verify(builder).and(any(Predicate[].class));
        verify(builder, never()).like(any(), anyString());
    }
}
