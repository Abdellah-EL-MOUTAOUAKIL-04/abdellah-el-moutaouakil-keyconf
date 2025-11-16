package ma.abdellah_el_moutaouakil.conferenceservice.feign;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import ma.abdellah_el_moutaouakil.conferenceservice.model.Keynote;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="keynote-service")
public interface KeynoteRestClient {
    @GetMapping("/api/keynotes/{id}")
    @CircuitBreaker(name = "keynoteCB", fallbackMethod = "getKeynoteByIdFallback")
    Keynote getKeynoteById(@PathVariable Long id);
    default Keynote getKeynoteByIdFallback(Long id, Throwable throwable) {
        return Keynote.builder()
                .id(id)
                .nom("Unknown")
                .prenom("Unknown")
                .email("unknown@gmail.com")
                .fonction("Unknown")
                .build();
    }
}
