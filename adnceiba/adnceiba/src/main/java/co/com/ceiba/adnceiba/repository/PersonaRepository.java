package co.com.ceiba.adnceiba.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.ceiba.adnceiba.domain.Persona;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {
    // ¡No necesitas escribir nada más!
    // JpaRepository ya te da: save(), findById(), findAll(), deleteById(), etc.
}
