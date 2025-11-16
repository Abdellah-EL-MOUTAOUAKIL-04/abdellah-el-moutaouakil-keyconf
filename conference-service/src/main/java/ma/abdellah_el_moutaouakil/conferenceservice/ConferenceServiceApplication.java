package ma.abdellah_el_moutaouakil.conferenceservice;

import ma.abdellah_el_moutaouakil.conferenceservice.entities.Conference;
import ma.abdellah_el_moutaouakil.conferenceservice.entities.ConferenceType;
import ma.abdellah_el_moutaouakil.conferenceservice.entities.Review;
import ma.abdellah_el_moutaouakil.conferenceservice.repository.ConferenceRespository;
import ma.abdellah_el_moutaouakil.conferenceservice.repository.ReviewRepository;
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
    CommandLineRunner init(ConferenceService conferenceService, ReviewRepository reviewRepository) {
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
            //Creez moi des review aleatoires
            Review r1=Review.builder()
                    .text("Great conference!")
                    .stars(5)
                    .date(LocalDate.now())
                    .conference(conference1)
                    .build();
            Review r2=Review.builder()
                    .text("Bad conference!")
                    .stars(1)
                    .date(LocalDate.now().minusDays(1))
                    .conference(conference1)
                    .build();
            Review r3=Review.builder()
                    .text("Average conference!")
                    .stars(3)
                    .date(LocalDate.now().minusDays(2))
                    .conference(conference2)
                    .build();
            reviewRepository.save(r1);
            reviewRepository.save(r2);
            reviewRepository.save(r3);
        };
    }
}
