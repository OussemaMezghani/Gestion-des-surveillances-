package fseg.informatique.GestionSurveillances.repository;

import fseg.informatique.GestionSurveillances.entity.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatiereRepository extends JpaRepository<Matiere, Integer> {

    // Exemple :
    // Matiere findByNomMatiere(String nomMatiere);
}
