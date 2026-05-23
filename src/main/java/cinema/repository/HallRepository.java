package cinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import cinema.model.entity.Hall;

public interface HallRepository extends JpaRepository<Hall, Long> {
}