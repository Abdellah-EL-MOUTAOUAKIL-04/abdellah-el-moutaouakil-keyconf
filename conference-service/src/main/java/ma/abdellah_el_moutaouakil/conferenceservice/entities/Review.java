package ma.abdellah_el_moutaouakil.conferenceservice.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Entity @Data @NoArgsConstructor
@AllArgsConstructor @Builder
public class Review {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private LocalDate date;
    private String text;
    @Min(1) @Max(5)
    private Integer stars;
    @ManyToOne(fetch = FetchType.LAZY)
    Conference conference;
}
