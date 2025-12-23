package fseg.informatique.GestionSurveillances.service;

import fseg.informatique.GestionSurveillances.dto.InfoVoeuxEnseignantDTO;
import fseg.informatique.GestionSurveillances.dto.VoeuDTO;
import fseg.informatique.GestionSurveillances.entity.Enseignant;
import fseg.informatique.GestionSurveillances.entity.EnseignantSeance;
import fseg.informatique.GestionSurveillances.entity.Seance;
import fseg.informatique.GestionSurveillances.exception.SessionException;
import fseg.informatique.GestionSurveillances.repository.EnseignantRepository;
import fseg.informatique.GestionSurveillances.repository.EnseignantSeanceRepository;
import fseg.informatique.GestionSurveillances.repository.SeanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VoeuServiceImpl implements VoeuService {

    private final EnseignantRepository enseignantRepository;
    private final SeanceRepository seanceRepository;
    private final EnseignantSeanceRepository enseignantSeanceRepository;

    public VoeuServiceImpl(EnseignantRepository enseignantRepository,
                           SeanceRepository seanceRepository,
                           EnseignantSeanceRepository enseignantSeanceRepository) {
        this.enseignantRepository = enseignantRepository;
        this.seanceRepository = seanceRepository;
        this.enseignantSeanceRepository = enseignantSeanceRepository;
    }

    @Override
    public EnseignantSeance createVoeu(Integer idEnseignant, Integer idSeance, Integer priorite) {
        Enseignant enseignant = enseignantRepository.findById(idEnseignant)
                .orElseThrow(() -> new RuntimeException("Enseignant non trouvé"));

        Seance seance = seanceRepository.findById(idSeance)
                .orElseThrow(() -> new RuntimeException("Séance non trouvée"));

        boolean existeDeja = enseignantSeanceRepository
                .existsByEnseignant_IdEnseignantAndSeance_IdSeance(idEnseignant, idSeance);
        
        if (existeDeja) {
            throw new SessionException("Vous avez déjà choisi cette séance.");
        }
        
        EnseignantSeance voeu = new EnseignantSeance();
        voeu.setEnseignant(enseignant);
        voeu.setSeance(seance);
        voeu.setPriorite(priorite);
        voeu.setStatut("EXPRIME");

        return enseignantSeanceRepository.save(voeu);
    }

    @Override
    public List<EnseignantSeance> getVoeuxByEnseignant(Integer idEnseignant) {
		return enseignantSeanceRepository.findByEnseignant_IdEnseignant(idEnseignant);
    }

    @Override
    public List<EnseignantSeance> getVoeuxBySeance(Integer idSeance) {
        return enseignantSeanceRepository.findBySeance_IdSeance(idSeance);
    }

    @Override
    public void deleteVoeu(Integer idVoeu) {
        enseignantSeanceRepository.deleteById(idVoeu);
    }

    // ➕ utilisé par /api/voeux/info-enseignant/{id}
    @Override
    public InfoVoeuxEnseignantDTO getInfoVoeuxEnseignant(Integer idEnseignant) {
        Enseignant enseignant = enseignantRepository.findById(idEnseignant)
                .orElseThrow(() -> new RuntimeException("Enseignant non trouvé"));

        // Charge maxi = champ chargeSurveillance du grade (adapter au besoin)
        int chargeMax = 0;
        if (enseignant.getGrade() != null && enseignant.getGrade().getChargeSurveillance() != null) {
            chargeMax = enseignant.getGrade().getChargeSurveillance();
        }

        List<EnseignantSeance> voeuxEntity =
                enseignantSeanceRepository.findByEnseignant_IdEnseignant(idEnseignant);

        List<VoeuDTO> voeux = voeuxEntity.stream().map(es -> {
            VoeuDTO dto = new VoeuDTO();
            dto.setIdEnseignantSeance(es.getIdEnseignantSeance());
            if (es.getSeance() != null) {
                if (es.getSeance().getDateSeance() != null) {
                    dto.setDateSeance(es.getSeance().getDateSeance().toString());
                }
                if (es.getSeance().getHoraire() != null) {
                    String h = es.getSeance().getHoraire().getHeureDebut()
                            + " - " + es.getSeance().getHoraire().getHeureFin();
                    dto.setHoraire(h);
                }
            }
            dto.setPriorite(es.getPriorite());
            dto.setStatut(es.getStatut());
            return dto;
        }).collect(Collectors.toList());

        InfoVoeuxEnseignantDTO info = new InfoVoeuxEnseignantDTO();
        info.setIdEnseignant(enseignant.getIdEnseignant());
        info.setNom(enseignant.getNom());
        info.setPrenom(enseignant.getPrenom());
        info.setEmail(enseignant.getEmail());
        info.setChargeMax(chargeMax);
        info.setVoeux(voeux);

        return info;
    }
}
