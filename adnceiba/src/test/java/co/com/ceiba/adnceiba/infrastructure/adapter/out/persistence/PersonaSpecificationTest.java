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
import static org.mockito.Mockito.times;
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
    private LocalDate fechaActual = LocalDate.now();
    private int anoNacimiento = fechaActual.getYear() - EDAD;
    private LocalDate fechaInicial = LocalDate.of(anoNacimiento -1, fechaActual.getMonthValue(), fechaActual.getDayOfMonth());
    private LocalDate fechaFinal = LocalDate.of(anoNacimiento, fechaActual.getMonthValue(), fechaActual.getDayOfMonth());


    @SuppressWarnings({"null","unchecked", "rawtypes"})
    @Test
    @DisplayName("Debe construir la especificación cuando se envía el nombre, apellido y edad")
    void debeConstruirSpecification_CuandoEnvieNombreApellidoEdad() {
        PersonaBusquedaAvanzada busqueda = unaPersonaBusquedaAvanzada()
                .conFechaInicial(fechaInicial)
                .conFechaFinal(fechaFinal)
                .build();

        when(root.get("nombre")).thenReturn(path);
        when(root.get("apellido")).thenReturn(path);
        when(root.get("fechaNacimiento")).thenReturn((Path) fechaNacimientoPath);
        when(builder.lower(any(Expression.class))).thenReturn(expression);
        when(builder.like(expression, "%" + busqueda.getNombre().toLowerCase() + "%")).thenReturn(predicate);
        when(builder.like(expression, "%" + busqueda.getApellido().toLowerCase() + "%")).thenReturn(predicate);
        when(builder.between(fechaNacimientoPath, fechaInicial, fechaFinal)).thenReturn(predicate);
        when(builder.and((Predicate[]) any(Predicate[].class))).thenReturn(predicate);

        Specification<PersonaEntidad> specification = PersonaSpecification.busquedaAvanzada(busqueda);

        Predicate resultado = specification.toPredicate(root, query, builder);

        assertEquals(predicate, resultado);
        verify(root).get("nombre");
        verify(root).get("apellido");
        verify(root).get("fechaNacimiento");
        verify(builder, times(2)).lower(any(Expression.class));
        verify(builder).like(expression,"%" + busqueda.getNombre().toLowerCase() + "%");
        verify(builder).like(expression,"%" + busqueda.getApellido().toLowerCase() + "%");
        verify(builder).between(fechaNacimientoPath,fechaInicial, fechaFinal);
        verify(builder).and((Predicate[]) any(Predicate[].class));
    }

    @SuppressWarnings({"null","unchecked", "rawtypes"})
    @Test
    @DisplayName("Debe construir la especificación cuando solo se envía el nombre y edad")
    void debeConstruirSpecification_CuandoSoloEnvieNombreYEdad() {
        PersonaBusquedaAvanzada busqueda = unaPersonaBusquedaAvanzada()
                .conApellido(null)
                .conFechaInicial(fechaInicial)
                .conFechaFinal(fechaFinal)
                .build();

        when(root.get("nombre")).thenReturn(path);
        when(root.get("fechaNacimiento")).thenReturn((Path) fechaNacimientoPath);
        when(builder.lower(any(Expression.class))).thenReturn(expression);
        when(builder.like(expression, "%" + busqueda.getNombre().toLowerCase() + "%")).thenReturn(predicate);
        when(builder.between(fechaNacimientoPath, fechaInicial, fechaFinal)).thenReturn(predicate);
        when(builder.and((Predicate[]) any(Predicate[].class))).thenReturn(predicate);

        Specification<PersonaEntidad> specification = PersonaSpecification.busquedaAvanzada(busqueda);

        Predicate resultado = specification.toPredicate(root, query, builder);

        assertEquals(predicate, resultado);
        verify(root).get("nombre");
        verify(root).get("fechaNacimiento");
        verify(builder).lower(any(Expression.class));
        verify(builder).like(expression,"%" + busqueda.getNombre().toLowerCase() + "%");
        verify(builder).between(fechaNacimientoPath,fechaInicial, fechaFinal);
        verify(builder).and((Predicate[]) any(Predicate[].class));
    }

    @SuppressWarnings({"null","unchecked", "rawtypes"})
    @Test
    @DisplayName("No debe agregar el filtro de nombre cuando el nombre está vacío")
    void noDebeAgregarFiltroNombre_CuandoNombreEstaVacio() {
        PersonaBusquedaAvanzada busqueda = unaPersonaBusquedaAvanzada()
                .conNombre("")
                .conApellido(null)
                .conFechaInicial(fechaInicial)
                .conFechaFinal(fechaFinal)
                .build();

        when(root.get("fechaNacimiento")).thenReturn((Path) fechaNacimientoPath);
        when(builder.between(fechaNacimientoPath, fechaInicial, fechaFinal)).thenReturn(predicate);
        when(builder.and((Predicate[]) any(Predicate[].class))).thenReturn(predicate);

        Specification<PersonaEntidad> specification = PersonaSpecification.busquedaAvanzada(busqueda);

        Predicate resultado = specification.toPredicate(root, query, builder);

        assertEquals(predicate, resultado);
        verify(root, never()).get("nombre");
        verify(root).get("fechaNacimiento");
        verify(builder, never()).like(expression,"%" + busqueda.getNombre().toLowerCase() + "%");
        verify(builder).between(fechaNacimientoPath,fechaInicial, fechaFinal);
        verify(builder).and((Predicate[]) any(Predicate[].class));
    }


    @SuppressWarnings({"null","unchecked", "rawtypes"})
    @Test
    @DisplayName("Debe construir la especificación cuando solo se envía el apellido y edad")
    void debeConstruirSpecification_CuandoSoloEnvieApellidoYEdad() {
        PersonaBusquedaAvanzada busqueda = unaPersonaBusquedaAvanzada()
                .conNombre(null)
                .conFechaInicial(fechaInicial)
                .conFechaFinal(fechaFinal)
                .build();

        when(root.get("apellido")).thenReturn(path);
        when(root.get("fechaNacimiento")).thenReturn((Path) fechaNacimientoPath);
        when(builder.lower(any(Expression.class))).thenReturn(expression);
        when(builder.like(expression, "%" + busqueda.getApellido().toLowerCase() + "%")).thenReturn(predicate);
        when(builder.between(fechaNacimientoPath, fechaInicial, fechaFinal)).thenReturn(predicate);
        when(builder.and((Predicate[]) any(Predicate[].class))).thenReturn(predicate);

        Specification<PersonaEntidad> specification = PersonaSpecification.busquedaAvanzada(busqueda);

        Predicate resultado = specification.toPredicate(root, query, builder);

        assertEquals(predicate, resultado);
        verify(root).get("apellido");
        verify(root).get("fechaNacimiento");
        verify(builder).lower(any(Expression.class));
        verify(builder).like(expression,"%" + busqueda.getApellido().toLowerCase() + "%");
        verify(builder).between(fechaNacimientoPath,fechaInicial, fechaFinal);
        verify(builder).and((Predicate[]) any(Predicate[].class));
    }

    @SuppressWarnings({"null","unchecked", "rawtypes"})
    @Test
    @DisplayName("No debe agregar el filtro de apellido cuando el apellido está vacío")
    void noDebeAgregarFiltroApellido_CuandoApellidoEstaVacio() {
        PersonaBusquedaAvanzada busqueda = unaPersonaBusquedaAvanzada()
                .conNombre(null)
                .conApellido("")
                .conFechaInicial(fechaInicial)
                .conFechaFinal(fechaFinal)
                .build();

        when(root.get("fechaNacimiento")).thenReturn((Path) fechaNacimientoPath);
        when(builder.between(fechaNacimientoPath, fechaInicial, fechaFinal)).thenReturn(predicate);
        when(builder.and((Predicate[]) any(Predicate[].class))).thenReturn(predicate);

        Specification<PersonaEntidad> specification = PersonaSpecification.busquedaAvanzada(busqueda);

        Predicate resultado = specification.toPredicate(root, query, builder);

        assertEquals(predicate, resultado);
        verify(root, never()).get("apellido");
        verify(root).get("fechaNacimiento");
        verify(builder, never()).like(expression,"%" + busqueda.getApellido().toLowerCase() + "%");
        verify(builder).between(fechaNacimientoPath,fechaInicial, fechaFinal);
        verify(builder).and((Predicate[]) any(Predicate[].class));
    }

    @SuppressWarnings({"null","unchecked", "rawtypes"})
    @Test
    @DisplayName("Debe construir la especificación cuando solo se envía la edad")
    void debeConstruirSpecification_CuandoSoloEnvieEdad() {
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

    @Test
    @DisplayName("No debe agregar el filtro de edad cuando la fecha inicial es nula")
    void noDebeAgregarFiltroEdad_CuandoFechaInicialEsNula() {

        PersonaBusquedaAvanzada busqueda = unaPersonaBusquedaAvanzada()
                .conFechaInicial(null)
                .conFechaFinal(fechaFinal)
                .build();

        when(builder.and((Predicate[]) any(Predicate[].class))).thenReturn(predicate);

        Specification<PersonaEntidad> specification = PersonaSpecification.busquedaAvanzada(busqueda);

        Predicate resultado = specification.toPredicate(root, query, builder);

        assertEquals(predicate, resultado);
        verify(root, never()).get("fechaNacimiento");
        verify(builder, never()).between(fechaNacimientoPath,fechaInicial, fechaFinal);
        verify(builder).and((Predicate[]) any(Predicate[].class));
    }

    @Test
    @DisplayName("No debe agregar el filtro de edad cuando la fecha final es nula")
    void noDebeAgregarFiltroEdad_CuandoFechaFinalEsNula() {

        PersonaBusquedaAvanzada busqueda = unaPersonaBusquedaAvanzada()
                .conFechaInicial(fechaInicial)
                .conFechaFinal(null)
                .build();

        when(builder.and((Predicate[]) any(Predicate[].class))).thenReturn(predicate);

        Specification<PersonaEntidad> specification = PersonaSpecification.busquedaAvanzada(busqueda);

        Predicate resultado = specification.toPredicate(root, query, builder);

        assertEquals(predicate, resultado);
        verify(root, never()).get("fechaNacimiento");
        verify(builder, never()).between(fechaNacimientoPath,fechaInicial, fechaFinal);
        verify(builder).and((Predicate[]) any(Predicate[].class));
    }
}
