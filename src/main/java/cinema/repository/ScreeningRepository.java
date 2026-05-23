package cinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import cinema.model.entity.Screening;

import java.time.LocalDateTime;
import java.util.List;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {

    // Найти все сеансы после текущего времени
    List<Screening> findByStartTimeAfter(LocalDateTime time);

    // Найти сеансы конкретного фильма
    List<Screening> findByMovieId(Long movieId);
}