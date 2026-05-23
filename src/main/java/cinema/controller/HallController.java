package cinema.controller;

import org.springframework.web.bind.annotation.*;
import cinema.model.entity.Hall;
import cinema.service.HallService;

import java.util.List;

@RestController
@RequestMapping("/api/halls")
public class HallController {

    private final HallService hallService;

    public HallController(HallService hallService) {
        this.hallService = hallService;
    }

    @GetMapping
    public List<Hall> getAll() {
        return hallService.findAll();
    }

    @GetMapping("/{id}")
    public Hall getById(@PathVariable Long id) {
        return hallService.findById(id);
    }

    @PostMapping
    public Hall create(@RequestBody Hall hall) {
        return hallService.save(hall);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        hallService.deleteById(id);
    }
}