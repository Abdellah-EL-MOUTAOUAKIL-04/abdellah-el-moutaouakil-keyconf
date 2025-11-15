package ma.abdellah_el_moutaouakil.keynoteservice;

import ma.abdellah_el_moutaouakil.keynoteservice.entities.Keynote;
import ma.abdellah_el_moutaouakil.keynoteservice.repository.KeynoteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class KeynoteServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(KeynoteServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner  commandLineRunner(KeynoteRepository keynoteRepository) {
        return args -> {
            Keynote k1= Keynote.builder()
                    .nom("Doe")
                    .prenom("John")
                    .email("johndoe@gmail.com")
                    .fonction("Developer Advocate")
                    .build();
            Keynote k2=Keynote.builder()
                    .nom("Smith")
                    .prenom("Jane")
                    .email("smith@gmail.com")
                    .fonction("Software Engineer")
                    .build();
            keynoteRepository.save(k1);
            keynoteRepository.save(k2);
        };
    }
}
