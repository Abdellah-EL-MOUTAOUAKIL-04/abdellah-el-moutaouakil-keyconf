package ma.abdellah_el_moutaouakil.conferenceservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.abdellah_el_moutaouakil.conferenceservice.model.Keynote;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity @Data @NoArgsConstructor
@AllArgsConstructor @Builder
public class Conference {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String title;
    @Enumerated(EnumType.STRING)
    private ConferenceType type;
    private LocalDate date;
    private Double duration;
    private Integer numberOfRegistrants;
    private Double score;
    @ElementCollection
    private List<Long> keynotesIds = new ArrayList<>();
    @Transient
    List<Keynote> keynotes = new ArrayList<>();
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Review> reviews = new ArrayList<>();
}
