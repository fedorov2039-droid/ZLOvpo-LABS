package cinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import cinema.model.entity.UserSession;

import java.util.Optional;

public interface UserSessionRepository extends JpaRepository<UserSession, Long> {

    Optional<UserSession> findByRefreshTokenHash(String refreshTokenHash);
}