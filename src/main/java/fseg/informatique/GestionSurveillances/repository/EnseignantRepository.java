package fseg.informatique.GestionSurveillances.repository;

import fseg.informatique.GestionSurveillances.entity.Enseignant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EnseignantRepository extends JpaRepository<Enseignant, Integer> {

    // Recherche par email (pour login)
    Optional<Enseignant> findByEmail(String email);

    // (optionnel) Recherche par email + mot de passe si tu veux l'utiliser ailleurs
    Optional<Enseignant> findByEmailAndMotDePasse(String email, String motDePasse);
}
