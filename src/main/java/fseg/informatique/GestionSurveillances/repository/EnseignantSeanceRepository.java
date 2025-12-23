package fseg.informatique.GestionSurveillances.repository;

import fseg.informatique.GestionSurveillances.entity.EnseignantSeance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnseignantSeanceRepository extends JpaRepository<EnseignantSeance, Integer> {

	List<EnseignantSeance> findByEnseignant_IdEnseignant(Integer idEnseignant);

    List<EnseignantSeance> findBySeance_IdSeance(Integer idSeance);

    boolean existsByEnseignant_IdEnseignantAndSeance_IdSeance(Integer idEnseignant, Integer idSeance);

    int countByEnseignant_IdEnseignant(Integer idEnseignant);

    long countBySeance_IdSeance(Integer idSeance);
}
