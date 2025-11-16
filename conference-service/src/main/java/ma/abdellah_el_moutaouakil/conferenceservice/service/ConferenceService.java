package ma.abdellah_el_moutaouakil.conferenceservice.service;

import ma.abdellah_el_moutaouakil.conferenceservice.dtos.ConferenceDTO;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ConferenceService {
    ConferenceDTO saveConference(ConferenceDTO conference);
    ConferenceDTO updateConference(Long id, ConferenceDTO conference);
    ConferenceDTO getConferenceById(Long id);
    void deleteConference(Long id);
    List<ConferenceDTO> getConferences();
}
