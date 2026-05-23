package cinema.controller;

import org.springframework.web.bind.annotation.*;
import cinema.model.entity.Screening;
import cinema.service.ScreeningService;

import java.util.List;

@RestController
@RequestMapping("/api/screenings")
public class ScreeningController {

    private final ScreeningService screeningService;

    public ScreeningController(ScreeningService screeningService) {
        this.screeningService = screeningService;
    }

    @GetMapping
    public List<Screening> getAll() {
        return screeningService.findAll();
    }

    @GetMapping("/{id}")
    public Screening getById(@PathVariable Long id) {
        return screeningService.findById(id);
    }

    // будущие сеансы
    @GetMapping("/upcoming")
    public List<Screening> getUpcoming() {
        return screeningService.findUpcoming();
    }

    // по фильму
    @GetMapping("/movie/{movieId}")
    public List<Screening> getByMovie(@PathVariable Long movieId) {
        return screeningService.findByMovie(movieId);
    }

    @PostMapping
    public Screening create(@RequestBody Screening screening) {
        return screeningService.save(screening);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        screeningService.deleteById(id);
    }
}