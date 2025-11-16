package ma.abdellah_el_moutaouakil.conferenceservice.dtos;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.sql.Timestamp;

@Builder
@Data
public class ErrorResponseDTO {
    private String message;
    private String details;
    private HttpStatus status;
    private Timestamp timestamp;
}
