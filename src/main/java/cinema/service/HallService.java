package cinema.service;

import org.springframework.stereotype.Service;
import cinema.model.entity.Hall;
import cinema.repository.HallRepository;

import java.util.List;

@Service
public class HallService {

    private final HallRepository hallRepository;

    public HallService(HallRepository hallRepository) {
        this.hallRepository = hallRepository;
    }

    public List<Hall> findAll() {
        return hallRepository.findAll();
    }

    public Hall findById(Long id) {
        return hallRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Зал не найден"));
    }

    public Hall save(Hall hall) {
        return hallRepository.save(hall);
    }

    public void deleteById(Long id) {
        hallRepository.deleteById(id);
    }
}