package fseg.informatique.GestionSurveillances.service;

import fseg.informatique.GestionSurveillances.entity.Matiere;
import fseg.informatique.GestionSurveillances.repository.MatiereRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatiereServiceImpl implements MatiereService {

    private final MatiereRepository matiereRepository;

    public MatiereServiceImpl(MatiereRepository matiereRepository) {
        this.matiereRepository = matiereRepository;
    }

    @Override
    public List<Matiere> getAll() {
        return matiereRepository.findAll();
    }

    @Override
    public Matiere getById(Integer id) {
        return matiereRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matière non trouvée"));
    }

    @Override
    public Matiere create(Matiere matiere) {
        return matiereRepository.save(matiere);
    }

    @Override
    public Matiere update(Integer id, Matiere matiere) {
        Matiere existing = getById(id);
        existing.setNomMatiere(matiere.getNomMatiere());
        existing.setNbPaquets(matiere.getNbPaquets());
        return matiereRepository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        matiereRepository.deleteById(id);
    }
}
