package fseg.informatique.GestionSurveillances.repository;

import fseg.informatique.GestionSurveillances.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Integer> {
}
