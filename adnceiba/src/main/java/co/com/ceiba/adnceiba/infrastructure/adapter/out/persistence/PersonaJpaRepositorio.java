package co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonaJpaRepositorio extends JpaRepository<PersonaEntidad, Long> {

    boolean existsByEmailAndIdNot(String email, Long id);

    List<PersonaEntidad> findByApellidoContaining(String apellido);// realizar
}