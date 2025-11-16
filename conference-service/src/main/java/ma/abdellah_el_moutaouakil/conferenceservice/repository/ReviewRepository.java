package ma.abdellah_el_moutaouakil.conferenceservice.repository;

import ma.abdellah_el_moutaouakil.conferenceservice.entities.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review,Long> {
}
