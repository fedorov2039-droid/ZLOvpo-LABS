package cinema.service;

import org.springframework.stereotype.Service;
import cinema.model.entity.Screening;
import cinema.repository.ScreeningRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ScreeningService {

    private final ScreeningRepository screeningRepository;

    public ScreeningService(ScreeningRepository screeningRepository) {
        this.screeningRepository = screeningRepository;
    }

    public List<Screening> findAll() {
        return screeningRepository.findAll();
    }

    public Screening findById(Long id) {
        return screeningRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Сеанс не найден"));
    }

    public List<Screening> findUpcoming() {
        return screeningRepository.findByStartTimeAfter(LocalDateTime.now());
    }

    public List<Screening> findByMovie(Long movieId) {
        return screeningRepository.findByMovieId(movieId);
    }

    public Screening save(Screening screening) {
        return screeningRepository.save(screening);
    }

    public void deleteById(Long id) {
        screeningRepository.deleteById(id);
    }
}