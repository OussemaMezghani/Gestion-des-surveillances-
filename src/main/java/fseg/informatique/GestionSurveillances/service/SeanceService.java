package fseg.informatique.GestionSurveillances.service;

import fseg.informatique.GestionSurveillances.entity.Seance;
import fseg.informatique.GestionSurveillances.dto.SeanceDisponibiliteDTO;

import java.time.LocalDate;
import java.util.List;

public interface SeanceService {

    List<Seance> getAll();

    Seance getById(Integer id);

    Seance create(Seance seance);

    Seance update(Integer id, Seance seance);

    void delete(Integer id);

    List<Seance> getByDate(LocalDate date);

    // 🔴 Méthode utilisée par le contrôleur /api/seances/disponibles/{idEnseignant}
    List<SeanceDisponibiliteDTO> getSeancesDisponiblesPourEnseignant(Integer idEnseignant);
}
