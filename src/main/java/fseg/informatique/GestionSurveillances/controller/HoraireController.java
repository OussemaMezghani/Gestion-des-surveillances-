package fseg.informatique.GestionSurveillances.controller;

import fseg.informatique.GestionSurveillances.entity.Horaire;
import fseg.informatique.GestionSurveillances.service.HoraireService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/horaires")
@CrossOrigin(origins = "*")

public class HoraireController {

    private final HoraireService horaireService;

    public HoraireController(HoraireService horaireService) {
        this.horaireService = horaireService;
    }

    @GetMapping
    public ResponseEntity<List<Horaire>> getAll() {
        return ResponseEntity.ok(horaireService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Horaire> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(horaireService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Horaire> create(@RequestBody Horaire horaire) {
        return ResponseEntity.ok(horaireService.create(horaire));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Horaire> update(@PathVariable Integer id,
                                          @RequestBody Horaire horaire) {
        return ResponseEntity.ok(horaireService.update(id, horaire));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        horaireService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
