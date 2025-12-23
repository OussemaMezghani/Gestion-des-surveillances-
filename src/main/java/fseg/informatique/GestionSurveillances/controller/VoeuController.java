package fseg.informatique.GestionSurveillances.controller;

import fseg.informatique.GestionSurveillances.dto.EnseignantSeanceResponse;
import fseg.informatique.GestionSurveillances.dto.InfoVoeuxEnseignantDTO;
import fseg.informatique.GestionSurveillances.dto.VoeuRequest;
import fseg.informatique.GestionSurveillances.entity.EnseignantSeance;
import fseg.informatique.GestionSurveillances.service.VoeuService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/voeux")
@CrossOrigin(origins = "http://localhost:3000") // adapte au port du front
public class VoeuController {

    private final VoeuService voeuService;

    public VoeuController(VoeuService voeuService) {
        this.voeuService = voeuService;
    }

    // ✅ maintenant on lit le JSON envoyé par React
    @PostMapping
	public ResponseEntity<EnseignantSeanceResponse> createVoeu(
            @RequestBody VoeuRequest request) {
    	
        EnseignantSeance voeu = voeuService.createVoeu(
                request.getIdEnseignant(),
                request.getIdSeance(),
                request.getPriorite()
        );
        EnseignantSeanceResponse resp = new EnseignantSeanceResponse(
        		voeu.getEnseignant(),
        		voeu.getPriorite());

        return ResponseEntity.ok(resp);
    }

    @GetMapping("/enseignant/{idEnseignant}")
    public ResponseEntity<List<EnseignantSeance>> getVoeuxByEnseignant(
            @PathVariable Integer idEnseignant) {

        return ResponseEntity.ok(voeuService.getVoeuxByEnseignant(idEnseignant));
    }

    @GetMapping("/seance/{idSeance}")
    public ResponseEntity<List<EnseignantSeance>> getVoeuxBySeance(
            @PathVariable Integer idSeance) {

        return ResponseEntity.ok(voeuService.getVoeuxBySeance(idSeance));
    }

    @DeleteMapping("/{idVoeu}")
    public ResponseEntity<Void> deleteVoeu(@PathVariable Integer idVoeu) {
        voeuService.deleteVoeu(idVoeu);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/info-enseignant/{idEnseignant}")
    public ResponseEntity<InfoVoeuxEnseignantDTO> getInfoEnseignant(
            @PathVariable Integer idEnseignant) {

        return ResponseEntity.ok(voeuService.getInfoVoeuxEnseignant(idEnseignant));
    }
}
