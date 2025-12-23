package fseg.informatique.GestionSurveillances.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;   // GetMapping, PostMapping, etc.

import fseg.informatique.GestionSurveillances.entity.Enseignant;
import fseg.informatique.GestionSurveillances.service.EnseignantService;

@RestController                      // <-- plutôt que @Controller
@RequestMapping("/api/enseignants")
@CrossOrigin(origins = "*")

public class EnseignantController {

    private final EnseignantService enseignantService;

    public EnseignantController(EnseignantService enseignantService) {
        this.enseignantService = enseignantService;
    }

    @GetMapping
    public ResponseEntity<List<Enseignant>> getAll() {
        return ResponseEntity.ok(enseignantService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enseignant> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(enseignantService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Enseignant> create(@RequestBody Enseignant enseignant) {
        return ResponseEntity.ok(enseignantService.create(enseignant));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Enseignant> update(@PathVariable Integer id,
                                             @RequestBody Enseignant enseignant) {
        return ResponseEntity.ok(enseignantService.update(id, enseignant));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        enseignantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
