package fseg.informatique.GestionSurveillances.service;

import fseg.informatique.GestionSurveillances.entity.Enseignant;
import java.util.List;

public interface EnseignantService {
    List<Enseignant> getAll();
    Enseignant getById(Integer id);
    Enseignant create(Enseignant enseignant);
    Enseignant update(Integer id, Enseignant enseignant);
    void delete(Integer id);

    // 🔐 pour l’authentification
    Enseignant login(String email, String motDePasse);
}
