package fseg.informatique.GestionSurveillances.service;

import fseg.informatique.GestionSurveillances.dto.InfoVoeuxEnseignantDTO;
import fseg.informatique.GestionSurveillances.entity.EnseignantSeance;

import java.util.List;

public interface VoeuService {

	EnseignantSeance createVoeu(Integer idEnseignant, Integer idSeance, Integer priorite);

    List<EnseignantSeance> getVoeuxByEnseignant(Integer idEnseignant);

    List<EnseignantSeance> getVoeuxBySeance(Integer idSeance);

    void deleteVoeu(Integer idVoeu);

    // ➕ pour la page Voeux.jsx
    InfoVoeuxEnseignantDTO getInfoVoeuxEnseignant(Integer idEnseignant);
}
