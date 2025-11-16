package ma.abdellah_el_moutaouakil.conferenceservice.service;

import ma.abdellah_el_moutaouakil.conferenceservice.dtos.ConferenceDTO;
import ma.abdellah_el_moutaouakil.conferenceservice.entities.Conference;
import ma.abdellah_el_moutaouakil.conferenceservice.exceptions.ConferenceNotFoundException;
import ma.abdellah_el_moutaouakil.conferenceservice.repository.ConferenceRespository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConferenceServiceImpl implements ConferenceService {

    @Autowired
    private ConferenceRespository conferenceRespository;

    @Autowired
    private ModelMapper modelMapper;

    private ConferenceDTO toDTO(Conference conference) {
        return modelMapper.map(conference, ConferenceDTO.class);
    }

    private Conference fromDTO(ConferenceDTO dto) {
        return modelMapper.map(dto, Conference.class);
    }

    @Override
    public ConferenceDTO saveConference(ConferenceDTO conferenceDTO) {
        Conference conference = fromDTO(conferenceDTO);
        Conference saved = conferenceRespository.save(conference);
        return toDTO(saved);
    }

    @Override
    public ConferenceDTO updateConference(Long id, ConferenceDTO conferenceDTO) {

        Conference existing = conferenceRespository.findById(id)
                .orElseThrow(() ->
                        new ConferenceNotFoundException(
                                "The conference you try to update does not exist %d".formatted(id)));

        Conference incoming = fromDTO(conferenceDTO);

        existing.setTitle(incoming.getTitle());
        existing.setType(incoming.getType());
        existing.setDate(incoming.getDate());
        existing.setDuration(incoming.getDuration());
        existing.setNumberOfRegistrants(incoming.getNumberOfRegistrants());
        existing.setScore(incoming.getScore());
        existing.setKeynotesIds(incoming.getKeynotesIds());
        existing.setKeynotes(incoming.getKeynotes());
        existing.setReviews(incoming.getReviews());

        Conference saved = conferenceRespository.save(existing);
        return toDTO(saved);
    }

    @Override
    public ConferenceDTO getConferenceById(Long id) {
        Conference conference = conferenceRespository.findById(id)
                .orElseThrow(() ->
                        new ConferenceNotFoundException(
                                "Conference not found %d".formatted(id)));

        return toDTO(conference);
    }

    @Override
    public void deleteConference(Long id) {
        conferenceRespository.findById(id)
                .orElseThrow(() ->
                        new ConferenceNotFoundException(
                                "The conference you try to delete does not exist %d".formatted(id)));

        conferenceRespository.deleteById(id);
    }

    @Override
    public List<ConferenceDTO> getConferences() {
        return conferenceRespository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }
}
