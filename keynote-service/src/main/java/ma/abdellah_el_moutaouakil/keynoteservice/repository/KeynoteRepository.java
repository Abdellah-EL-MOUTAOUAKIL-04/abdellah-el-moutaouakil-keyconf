package ma.abdellah_el_moutaouakil.keynoteservice.repository;

import ma.abdellah_el_moutaouakil.keynoteservice.entities.Keynote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

@Repository
@RestResource
public interface KeynoteRepository extends JpaRepository<Keynote,Long> {
}
