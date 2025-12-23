package fseg.informatique.GestionSurveillances.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "enseignant_seance")
public class EnseignantSeance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_enseignant_seance")
    private Integer idEnseignantSeance;

    @ManyToOne
    @JoinColumn(name = "id_enseignant", nullable = false)
    private Enseignant enseignant;

    @ManyToOne
    @JoinColumn(name = "id_seance", nullable = false)
    private Seance seance;

    @Column(name = "priorite")
    private Integer priorite;

    @Column(name = "statut", length = 255)
    private String statut;

    public EnseignantSeance() {
    }

    public Integer getIdEnseignantSeance() {
        return idEnseignantSeance;
    }

    public void setIdEnseignantSeance(Integer idEnseignantSeance) {
        this.idEnseignantSeance = idEnseignantSeance;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(Enseignant enseignant) {
        this.enseignant = enseignant;
    }

    public Seance getSeance() {
        return seance;
    }

    public void setSeance(Seance seance) {
        this.seance = seance;
    }

    public Integer getPriorite() {
        return priorite;
    }

    public void setPriorite(Integer priorite) {
        this.priorite = priorite;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
