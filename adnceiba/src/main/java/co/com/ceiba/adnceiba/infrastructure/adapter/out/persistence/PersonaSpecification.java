package co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import co.com.ceiba.adnceiba.domain.model.PersonaBusquedaAvanzada;
import jakarta.persistence.criteria.Predicate;

public class PersonaSpecification {

    private PersonaSpecification() {
    }

    public static Specification<PersonaEntidad> busquedaAvanzada(PersonaBusquedaAvanzada personaBusquedaAvanzada) {

        return (root, query, builder) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (personaBusquedaAvanzada.getNombre() != null && !personaBusquedaAvanzada.getNombre().isEmpty()) {
                predicates.add(builder.like(builder.lower(root.get("nombre")),
                        "%" + personaBusquedaAvanzada.getNombre().toLowerCase() + "%"));
            }

            if (personaBusquedaAvanzada.getApellido() != null && !personaBusquedaAvanzada.getApellido().isEmpty()) {
                predicates.add(builder.like(builder.lower(root.get("apellido")),
                        "%" + personaBusquedaAvanzada.getApellido().toLowerCase() + "%"));
            }

            if (personaBusquedaAvanzada.getFechaInicio() != null && personaBusquedaAvanzada.getFechaFinal() != null){
            predicates.add(builder.between(root.get("fechaNacimiento"), personaBusquedaAvanzada.getFechaInicio(), personaBusquedaAvanzada.getFechaFinal()));
            }

            return builder.and(predicates.toArray(Predicate[]::new));
        };
    }
}