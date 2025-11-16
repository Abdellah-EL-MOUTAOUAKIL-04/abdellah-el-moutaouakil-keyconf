package ma.abdellah_el_moutaouakil.conferenceservice;

import ma.abdellah_el_moutaouakil.conferenceservice.entities.Conference;
import ma.abdellah_el_moutaouakil.conferenceservice.entities.ConferenceType;
import ma.abdellah_el_moutaouakil.conferenceservice.repository.ConferenceRespository;
import ma.abdellah_el_moutaouakil.conferenceservice.service.ConferenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
@EnableFeignClients
public class ConferenceServiceApplication {

    @Autowired
    ConferenceRespository conferenceRespository;

    public static void main(String[] args) {
        SpringApplication.run(ConferenceServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner init(ConferenceService conferenceService) {
        return args -> {
            //creez moi deux conferences avec des donnes aleatoires
            Conference conference1=Conference.builder()
                    .numberOfRegistrants(100)
                    .title("Conference 1")
                    .type(ConferenceType.ACADEMIC)
                    .date(LocalDate.now())
                    .keynotesIds(List.of(1L,2L))
                    .duration(200d)
                    .score(19.5)
                    .build();
            Conference conference2=Conference.builder()
                    .numberOfRegistrants(200)
                    .title("Conference 2")
                    .type(ConferenceType.COMMERCIAL)
                    .date(LocalDate.now().plusDays(10))
                    .keynotesIds(List.of(2L))
                    .duration(100D)
                    .score(15.5)
                    .build();
            conferenceRespository.save(conference1);
            conferenceRespository.save(conference2);
        };
    }
}
