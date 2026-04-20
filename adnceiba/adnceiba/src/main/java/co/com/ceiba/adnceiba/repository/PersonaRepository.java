package co.com.ceiba.adnceiba.repository;

import org.springframework.data.jpa.repository.JpaRepository;// interfaz de Spring que trae metodos listos para usar
import org.springframework.stereotype.Repository;//Spring la detecta automaticamente

import co.com.ceiba.adnceiba.domain.Persona;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {
    // ¡No necesitas escribir nada más!
    // JpaRepository ya te da: save(), findById(), findAll(), deleteById(), etc.

    boolean existsByEmailAndIdNot(String email, Long id);// esto lo necesitamos para las validaciones del email
}
