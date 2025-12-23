package fseg.informatique.GestionSurveillances.controller;

import fseg.informatique.GestionSurveillances.entity.Seance;
import fseg.informatique.GestionSurveillances.service.SeanceService;
import fseg.informatique.GestionSurveillances.dto.SeanceDisponibiliteDTO;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/seances")
@CrossOrigin(origins = "http://localhost:3000")   // front React
public class SeanceController {

    private final SeanceService seanceService;

    public SeanceController(SeanceService seanceService) {
        this.seanceService = seanceService;
    }

    // ───────────────── CRUD de base (optionnel pour admin) ─────────────────

    @GetMapping
    public ResponseEntity<List<Seance>> getAll() {
        return ResponseEntity.ok(seanceService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Seance> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(seanceService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Seance> create(@RequestBody Seance seance) {
        return ResponseEntity.ok(seanceService.create(seance));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Seance> update(@PathVariable Integer id,
                                         @RequestBody Seance seance) {
        return ResponseEntity.ok(seanceService.update(id, seance));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        seanceService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ex : /api/seances/by-date?date=2025-11-28
    @GetMapping("/by-date")
    public ResponseEntity<List<Seance>> getByDate(
            @RequestParam("date")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        return ResponseEntity.ok(seanceService.getByDate(date));
    }

    // ───────────────── Endpoint pour la page Vœux ─────────────────
    // utilisé par Voeux.jsx : GET /api/seances/disponibles/{idEnseignant}
    @GetMapping("/disponibles/{idEnseignant}")
    public ResponseEntity<List<SeanceDisponibiliteDTO>> getSeancesDisponibles(
            @PathVariable Integer idEnseignant) {

        List<SeanceDisponibiliteDTO> seances =
                seanceService.getSeancesDisponiblesPourEnseignant(idEnseignant);

        return ResponseEntity.ok(seances);
    }
}
