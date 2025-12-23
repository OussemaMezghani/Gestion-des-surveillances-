package fseg.informatique.GestionSurveillances.repository;

import fseg.informatique.GestionSurveillances.entity.Seance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SeanceRepository extends JpaRepository<Seance, Integer> {

    // Exemple : chercher les séances par date
    List<Seance> findByDateSeance(LocalDate dateSeance);
}
