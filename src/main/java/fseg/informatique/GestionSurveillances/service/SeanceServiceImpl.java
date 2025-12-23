package fseg.informatique.GestionSurveillances.service;

import fseg.informatique.GestionSurveillances.dto.SeanceDisponibiliteDTO;
import fseg.informatique.GestionSurveillances.entity.Seance;
import fseg.informatique.GestionSurveillances.repository.SeanceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SeanceServiceImpl implements SeanceService {

    private final SeanceRepository seanceRepository;

    public SeanceServiceImpl(SeanceRepository seanceRepository) {
        this.seanceRepository = seanceRepository;
    }

    @Override
    public List<Seance> getAll() {
        return seanceRepository.findAll();
    }

    @Override
    public Seance getById(Integer id) {
        return seanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Séance non trouvée id=" + id));
    }

    @Override
    public Seance create(Seance seance) {
        return seanceRepository.save(seance);
    }

    @Override
    public Seance update(Integer id, Seance seance) {
        Seance existing = getById(id);
        existing.setDateSeance(seance.getDateSeance());
        existing.setHoraire(seance.getHoraire());
        existing.setNbSurveillantsNecessaires(seance.getNbSurveillantsNecessaires());
        return seanceRepository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        seanceRepository.deleteById(id);
    }

    @Override
    public List<Seance> getByDate(LocalDate date) {
        return seanceRepository.findByDateSeance(date);
    }

    // ─────────────────────────────────────────────────────────────
    //  Séances disponibles pour la page des Vœux
    // ─────────────────────────────────────────────────────────────
    @Override
    public List<SeanceDisponibiliteDTO> getSeancesDisponiblesPourEnseignant(Integer idEnseignant) {
        // Pour l’instant : on renvoie toutes les séances, sans filtrer
        // par enseignant. Si tu veux exclure celles où il est déjà inscrit,
        // on pourra ajouter la logique plus tard.

        List<Seance> seances = seanceRepository.findAll();

        return seances.stream().map(seance -> {
            SeanceDisponibiliteDTO dto = new SeanceDisponibiliteDTO();

            dto.setIdSeance(seance.getIdSeance());

            // Date sous forme de string (YYYY-MM-DD)
            if (seance.getDateSeance() != null) {
                dto.setDateSeance(seance.getDateSeance().toString());
            }

            // Construire l’horaire : "08:30-10:30"
            if (seance.getHoraire() != null
                    && seance.getHoraire().getHeureDebut() != null
                    && seance.getHoraire().getHeureFin() != null) {
                String horaireStr = seance.getHoraire().getHeureDebut().toString()
                        + " - "
                        + seance.getHoraire().getHeureFin().toString();
                dto.setHoraire(horaireStr);
            }

            // Si tu n’as pas encore de champ "sommePaquets" dans Seance,
            // on met 0 ou null (ton front l’affichera juste comme vide).
            dto.setSommePaquets(0);

            // On utilise directement le champ déjà stocké en base
            dto.setNbSurveillantsNecessaires(
                    seance.getNbSurveillantsNecessaires() != null
                            ? seance.getNbSurveillantsNecessaires()
                            : 0
            );

            // Nombre d’enseignants déjà affectés à cette séance
            int nbEns = 0;
            if (seance.getEnseignantSeances() != null) {
                nbEns = seance.getEnseignantSeances().size();
            }
            dto.setNbEnseignantsChoisis(nbEns);

            return dto;
        }).collect(Collectors.toList());
    }
}
