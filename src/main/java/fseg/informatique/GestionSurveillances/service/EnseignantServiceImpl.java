package fseg.informatique.GestionSurveillances.service;

import fseg.informatique.GestionSurveillances.entity.Enseignant;
import fseg.informatique.GestionSurveillances.exception.BusinessException;
import fseg.informatique.GestionSurveillances.exception.ResourceNotFoundException;
import fseg.informatique.GestionSurveillances.repository.EnseignantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnseignantServiceImpl implements EnseignantService {

    private final EnseignantRepository enseignantRepository;

    public EnseignantServiceImpl(EnseignantRepository enseignantRepository) {
        this.enseignantRepository = enseignantRepository;
    }

    @Override
    public List<Enseignant> getAll() {
        return enseignantRepository.findAll();
    }

    @Override
    public Enseignant getById(Integer id) {
        return enseignantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant introuvable id=" + id));
    }

    @Override
    public Enseignant create(Enseignant enseignant) {
        return enseignantRepository.save(enseignant);
    }

    @Override
    public Enseignant update(Integer id, Enseignant enseignant) {
        Enseignant existing = getById(id);
        existing.setNom(enseignant.getNom());
        existing.setPrenom(enseignant.getPrenom());
        existing.setTel(enseignant.getTel());
        existing.setEmail(enseignant.getEmail());
        existing.setMotDePasse(enseignant.getMotDePasse());
        return enseignantRepository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        enseignantRepository.deleteById(id);
    }

    // 🔴 MÉTHODE LOGIN
    @Override
    public Enseignant login(String email, String motDePasse) {
        Enseignant ens = enseignantRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Enseignant introuvable avec email " + email));

        // on nettoie les deux côtés
        String mdpEnBase = ens.getMotDePasse() == null ? "" : ens.getMotDePasse().trim();
        String mdpSaisi  = motDePasse == null ? "" : motDePasse.trim();

        if (!mdpEnBase.equals(mdpSaisi)) {
            throw new BusinessException("Mot de passe incorrect");
        }

        return ens;
    }

}
