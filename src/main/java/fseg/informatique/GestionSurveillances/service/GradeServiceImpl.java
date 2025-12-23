package fseg.informatique.GestionSurveillances.service;

import fseg.informatique.GestionSurveillances.entity.Grade;
import fseg.informatique.GestionSurveillances.repository.GradeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradeServiceImpl implements GradeService {

    private final GradeRepository gradeRepository;

    public GradeServiceImpl(GradeRepository gradeRepository) {
        this.gradeRepository = gradeRepository;
    }

    @Override
    public List<Grade> getAll() {
        return gradeRepository.findAll();
    }

    @Override
    public Grade getById(Integer id) {
        return gradeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Grade non trouvé"));
    }

    @Override
    public Grade create(Grade grade) {
        return gradeRepository.save(grade);
    }

    @Override
    public Grade update(Integer id, Grade grade) {
        Grade existing = getById(id);
        existing.setGrade(grade.getGrade());
        existing.setChargeSurveillance(grade.getChargeSurveillance());
        return gradeRepository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        gradeRepository.deleteById(id);
    }
}
