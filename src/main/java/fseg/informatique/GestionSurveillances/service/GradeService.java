package fseg.informatique.GestionSurveillances.service;

import fseg.informatique.GestionSurveillances.entity.Grade;

import java.util.List;

public interface GradeService {

    List<Grade> getAll();

    Grade getById(Integer id);

    Grade create(Grade grade);

    Grade update(Integer id, Grade grade);

    void delete(Integer id);
}
