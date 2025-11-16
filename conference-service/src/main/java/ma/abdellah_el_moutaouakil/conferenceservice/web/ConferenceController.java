package ma.abdellah_el_moutaouakil.conferenceservice.web;

import ma.abdellah_el_moutaouakil.conferenceservice.dtos.ConferenceDTO;
import ma.abdellah_el_moutaouakil.conferenceservice.feign.KeynoteRestClient;
import ma.abdellah_el_moutaouakil.conferenceservice.service.ConferenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conferences")
public class ConferenceController {
    @Autowired
    ConferenceService conferenceService;
    @Autowired
    KeynoteRestClient keynoteRestClient;
    @GetMapping
    public List<ConferenceDTO> getConferences() {
        List<ConferenceDTO> conferences = conferenceService.getConferences();
        System.out.println("conferences : " + conferences);
        conferences.forEach(conference -> {
            conference.getKeynotesIds().forEach(keynoteId -> {
                System.out.println("keynoteId : " + keynoteId);
                conference.getKeynotes().add(keynoteRestClient.getKeynoteById(keynoteId));
            });
        });
        System.out.println("after rest client conferences : " + conferences);
        return conferences;
    }
    @GetMapping("/{id}")
    public ConferenceDTO getConferenceById(Long id) {
        ConferenceDTO conferenceById = conferenceService.getConferenceById(id);
        conferenceById.getKeynotesIds().forEach(keynoteId -> {
            conferenceById.getKeynotes().add(keynoteRestClient.getKeynoteById(keynoteId));
        });
        return conferenceById;
    }
    @PostMapping
    public ConferenceDTO saveConference(ConferenceDTO conferenceDTO) {
        ConferenceDTO conferenceDTO1 = conferenceService.saveConference(conferenceDTO);
        conferenceDTO1.getKeynotesIds().forEach(keynoteId -> {conferenceDTO1.getKeynotes().add(keynoteRestClient.getKeynoteById(keynoteId));});
        return conferenceDTO1;
    }
    @PutMapping("/{id}")
    public ConferenceDTO updateConference(@PathVariable Long id, @RequestBody ConferenceDTO conferenceDTO) {
        ConferenceDTO conferenceDTO1 = conferenceService.updateConference(id, conferenceDTO);
        conferenceDTO1.getKeynotesIds().forEach(keynoteId -> {conferenceDTO1.getKeynotes().add(keynoteRestClient.getKeynoteById(keynoteId));});
        return conferenceDTO1;
    }
    @DeleteMapping("/{id}")
    public void deleteConference(@PathVariable Long id) {
        conferenceService.deleteConference(id);
    }
}
