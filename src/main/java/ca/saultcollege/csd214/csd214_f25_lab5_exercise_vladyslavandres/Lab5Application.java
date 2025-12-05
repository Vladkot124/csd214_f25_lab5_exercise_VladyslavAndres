package ca.saultcollege.csd214.csd214_f25_lab5_exercise_vladyslavandres;

import ca.saultcollege.csd214.csd214_f25_lab5_exercise_vladyslavandres.entities.BookEntity;
import ca.saultcollege.csd214.csd214_f25_lab5_exercise_vladyslavandres.repositories.BookEntityRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class Lab5Application {

    public static void main(String[] args) {
        SpringApplication.run(Lab5Application.class, args);
    }

    @Bean
    CommandLineRunner seed(BookEntityRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                // example seed (only if your BookEntity has these setters/constructor)
                BookEntity b = new BookEntity();
                b.setName("Test Book");
                b.setPrice(new BigDecimal("9.99"));
                b.setAuthor("Author");
                b.setTitle("Title");
                repo.save(b);
            }
        };
    }
}
