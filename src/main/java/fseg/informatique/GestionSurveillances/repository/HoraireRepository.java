package fseg.informatique.GestionSurveillances.repository;

import fseg.informatique.GestionSurveillances.entity.Horaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HoraireRepository extends JpaRepository<Horaire, Integer> {
}
