package ma.abdellah_el_moutaouakil.conferenceservice.web;

import ma.abdellah_el_moutaouakil.conferenceservice.dtos.ErrorResponseDTO;
import ma.abdellah_el_moutaouakil.conferenceservice.exceptions.ConferenceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ConferenceNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleConferenceNotFoundException(ConferenceNotFoundException ex) {
        ErrorResponseDTO errorResponseDTO=ErrorResponseDTO.builder()
                .message(ex.getMessage())
                .details("The conference you are looking for does not exist")
                .status(HttpStatus.NOT_FOUND)
                .timestamp(Timestamp.valueOf(LocalDateTime.now()))
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDTO);
    }
    //@ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleAllException(Exception ex) {
        ErrorResponseDTO errorResponseDTO= ErrorResponseDTO.builder()
                .message("Unexpected error")
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .timestamp(Timestamp.valueOf(LocalDateTime.now()))
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponseDTO);
    }
}
