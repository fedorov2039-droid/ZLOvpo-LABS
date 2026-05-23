package cinema.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import cinema.model.entity.*;
import cinema.repository.*;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MovieRepository movieRepository;
    private final HallRepository hallRepository;
    private final ScreeningRepository screeningRepository;
    private final UserRepository userRepository;

    public DataInitializer(MovieRepository movieRepository,
                           HallRepository hallRepository,
                           ScreeningRepository screeningRepository,
                           UserRepository userRepository) {
        this.movieRepository = movieRepository;
        this.hallRepository = hallRepository;
        this.screeningRepository = screeningRepository;
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {

        // пользователь
        User user = new User("user", "user@mail.com", "123", Role.USER);
        userRepository.save(user);
        User user1 = new User("admin", "admin@mail.com", "123", Role.ADMIN);
        userRepository.save(user1);

        // фильмы
        Movie movie1 = new Movie("Inception", "Sci-Fi", 148);
        Movie movie2 = new Movie("Interstellar", "Sci-Fi", 169);
        movieRepository.save(movie1);
        movieRepository.save(movie2);

        // залы
        Hall hall1 = new Hall("Hall 1", 50);
        Hall hall2 = new Hall("Hall 2", 30);
        hallRepository.save(hall1);
        hallRepository.save(hall2);

        // сеансы
        Screening s1 = new Screening(movie1, hall1, LocalDateTime.now().plusHours(2));
        Screening s2 = new Screening(movie2, hall2, LocalDateTime.now().plusHours(5));
        screeningRepository.save(s1);
        screeningRepository.save(s2);
    }
}
