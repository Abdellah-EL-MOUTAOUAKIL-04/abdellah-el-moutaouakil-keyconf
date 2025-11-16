package ma.abdellah_el_moutaouakil.conferenceservice.repository;

import ma.abdellah_el_moutaouakil.conferenceservice.entities.Conference;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConferenceRespository extends JpaRepository<Conference,Long> {
}
