package co.com.ceiba.adnceiba.infrastructure.adapter.out.persistence;

//import java.time.LocalDate;

//import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
//import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonaJpaRepositorio extends JpaRepository<PersonaEntidad, Long>, JpaSpecificationExecutor<PersonaEntidad> {

    boolean existsByEmailAndIdNot(String email, Long id);
}