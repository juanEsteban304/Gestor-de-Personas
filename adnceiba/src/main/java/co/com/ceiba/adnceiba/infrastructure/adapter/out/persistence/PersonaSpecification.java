package co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;

public class PersonaSpecification {

    private PersonaSpecification() {
    }

    public static Specification<PersonaEntidad> busquedaAvanzada(String nombre, String apellido,Integer edad) {

        return (root, query, builder) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (nombre != null && !nombre.isEmpty()) {
                predicates.add(builder.like(builder.lower(root.get("nombre")),"%" + nombre.toLowerCase() + "%"));
            }

            if (apellido != null && !apellido.isEmpty()) {
                predicates.add(builder.like(builder.lower(root.get("apellido")),"%" + apellido.toLowerCase() + "%"));
            }

            if (edad != null){
                if(edad >= 25 && edad <= 40){

                    LocalDate fechaActul = LocalDate.now();
                    int anoNacimiento = fechaActul.getYear() - edad;
                    LocalDate fechaInicial = LocalDate.of(anoNacimiento,01,01);
                    LocalDate resultadoFecha = LocalDate.of(anoNacimiento, fechaActul.getMonthValue(), fechaActul.getDayOfMonth());

                    predicates.add(builder.between(root.get("fechaNacimiento"), fechaInicial, resultadoFecha));
                }
            }
            return builder.and(predicates.toArray(Predicate[]::new));
        };
    }
}