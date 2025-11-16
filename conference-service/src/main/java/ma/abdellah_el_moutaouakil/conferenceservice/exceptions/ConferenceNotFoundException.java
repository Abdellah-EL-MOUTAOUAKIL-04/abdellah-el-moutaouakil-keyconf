package ma.abdellah_el_moutaouakil.conferenceservice.exceptions;

public class ConferenceNotFoundException extends RuntimeException {
    public ConferenceNotFoundException(String message) {
        super(message);
    }
}
