package ma.abdellah_el_moutaouakil.conferenceservice.model;

import lombok.Builder;
import lombok.Data;

@Data @Builder
public class Keynote {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String fonction;
}
