package fseg.informatique.GestionSurveillances.controller;

import fseg.informatique.GestionSurveillances.entity.Matiere;
import fseg.informatique.GestionSurveillances.service.MatiereService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matieres")
@CrossOrigin(origins = "*")
public class MatiereController {

    private final MatiereService matiereService;

    public MatiereController(MatiereService matiereService) {
        this.matiereService = matiereService;
    }

    @GetMapping
    public ResponseEntity<List<Matiere>> getAll() {
        return ResponseEntity.ok(matiereService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Matiere> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(matiereService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Matiere> create(@RequestBody Matiere matiere) {
        return ResponseEntity.ok(matiereService.create(matiere));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Matiere> update(@PathVariable Integer id,
                                          @RequestBody Matiere matiere) {
        return ResponseEntity.ok(matiereService.update(id, matiere));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        matiereService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
