package ma.abdellah_el_moutaouakil.conferenceservice.repository;

import ma.abdellah_el_moutaouakil.conferenceservice.entities.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

@RepositoryRestResource
public interface ReviewRepository extends JpaRepository<Review,Long> {
}
