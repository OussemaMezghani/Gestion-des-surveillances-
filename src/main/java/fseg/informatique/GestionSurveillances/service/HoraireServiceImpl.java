package fseg.informatique.GestionSurveillances.service;

import fseg.informatique.GestionSurveillances.entity.Horaire;
import fseg.informatique.GestionSurveillances.repository.HoraireRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HoraireServiceImpl implements HoraireService {

    private final HoraireRepository horaireRepository;

    public HoraireServiceImpl(HoraireRepository horaireRepository) {
        this.horaireRepository = horaireRepository;
    }

    @Override
    public List<Horaire> getAll() {
        return horaireRepository.findAll();
    }

    @Override
    public Horaire getById(Integer id) {
        return horaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Horaire non trouvé"));
    }

    @Override
    public Horaire create(Horaire horaire) {
        return horaireRepository.save(horaire);
    }

    @Override
    public Horaire update(Integer id, Horaire horaire) {
        Horaire existing = getById(id);
        existing.setHeureDebut(horaire.getHeureDebut());
        existing.setHeureFin(horaire.getHeureFin());
        return horaireRepository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        horaireRepository.deleteById(id);
    }
}
