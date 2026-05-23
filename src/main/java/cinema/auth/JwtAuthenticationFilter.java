package cinema.auth;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import cinema.model.entity.SessionStatus;
import cinema.model.entity.UserSession;
import cinema.repository.UserSessionRepository;

import java.io.IOException;
import java.util.List;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider jwt;
    private final UserSessionRepository sessionRepo;

    public JwtAuthenticationFilter(JwtTokenProvider jwt,
                                   UserSessionRepository sessionRepo) {
        this.jwt = jwt;
        this.sessionRepo = sessionRepo;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        //Запрос даже не доходит до контроллера, пока не пройдет этот фильтр (извлечение):
        String token = header.substring(7);
//расшифровывает токен. Если токен поддельный, программа тут же выкинет ошибку (47 строка)
        try {
            Claims claims = jwt.parse(token).getBody();

            if (!"access".equals(claims.get("type"))) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }
            //ПРОВЕРКА СЕССИИ: (54-61)
            Long sessionId = claims.get("sessionId", Long.class);
            UserSession session = sessionRepo.findById(sessionId)
                    .orElseThrow();

            if (session.getStatus() != SessionStatus.ACTIVE) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }

            String username = claims.getSubject();
            String role = claims.get("role", String.class);

            var auth = new UsernamePasswordAuthenticationToken(
                    username,
                    null,
                    List.of(new SimpleGrantedAuthority("ROLE_" + role))
            );

            SecurityContextHolder.getContext().setAuthentication(auth);

        } catch (JwtException | IllegalArgumentException e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        filterChain.doFilter(request, response);
    }
}