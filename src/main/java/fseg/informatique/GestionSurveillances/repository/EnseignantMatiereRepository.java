package fseg.informatique.GestionSurveillances.repository;

import fseg.informatique.GestionSurveillances.entity.EnseignantMatiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnseignantMatiereRepository extends JpaRepository<EnseignantMatiere, Integer> {
}
