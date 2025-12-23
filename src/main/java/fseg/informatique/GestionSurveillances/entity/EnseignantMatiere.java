package fseg.informatique.GestionSurveillances.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "enseignant_matiere")
public class EnseignantMatiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_enseignant_matiere")
    private Integer idEnseignantMatiere;

    @ManyToOne
    @JoinColumn(name = "id_enseignant", nullable = false)
    private Enseignant enseignant;

    @ManyToOne
    @JoinColumn(name = "id_matiere", nullable = false)
    private Matiere matiere;

    public EnseignantMatiere() {
    }

    public Integer getIdEnseignantMatiere() {
        return idEnseignantMatiere;
    }

    public void setIdEnseignantMatiere(Integer idEnseignantMatiere) {
        this.idEnseignantMatiere = idEnseignantMatiere;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(Enseignant enseignant) {
        this.enseignant = enseignant;
    }

    public Matiere getMatiere() {
        return matiere;
    }

    public void setMatiere(Matiere matiere) {
        this.matiere = matiere;
    }
}
