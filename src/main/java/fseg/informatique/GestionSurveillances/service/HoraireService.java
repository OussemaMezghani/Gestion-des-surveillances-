package fseg.informatique.GestionSurveillances.service;

import fseg.informatique.GestionSurveillances.entity.Horaire;

import java.util.List;

public interface HoraireService {

    List<Horaire> getAll();

    Horaire getById(Integer id);

    Horaire create(Horaire horaire);

    Horaire update(Integer id, Horaire horaire);

    void delete(Integer id);
}
