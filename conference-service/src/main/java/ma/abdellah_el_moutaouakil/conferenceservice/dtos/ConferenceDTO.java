package ma.abdellah_el_moutaouakil.conferenceservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.abdellah_el_moutaouakil.conferenceservice.entities.ConferenceType;
import ma.abdellah_el_moutaouakil.conferenceservice.entities.Review;
import ma.abdellah_el_moutaouakil.conferenceservice.model.Keynote;

import java.time.LocalDate;
import java.util.List;

@Builder @Data @NoArgsConstructor @AllArgsConstructor
public class ConferenceDTO {
    private Long id;
    private String title;
    private ConferenceType type;
    private LocalDate date;
    private Double duration;
    private Integer numberOfRegistrants;
    private Double score;
    private List<Long> keynotesIds;
    private List<Keynote> keynotes;
    private List<Review> reviews;
}
