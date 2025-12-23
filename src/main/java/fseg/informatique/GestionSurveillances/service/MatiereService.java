package fseg.informatique.GestionSurveillances.service;

import fseg.informatique.GestionSurveillances.entity.Matiere;

import java.util.List;

public interface MatiereService {

    List<Matiere> getAll();

    Matiere getById(Integer id);

    Matiere create(Matiere matiere);

    Matiere update(Integer id, Matiere matiere);

    void delete(Integer id);
}
