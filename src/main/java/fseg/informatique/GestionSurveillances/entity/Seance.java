package fseg.informatique.GestionSurveillances.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "seance")
public class Seance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_seance")
    private Integer idSeance;

    @Column(name = "date_seance", nullable = false)
    private LocalDate dateSeance;

    @ManyToOne
    @JoinColumn(name = "id_horaire", nullable = false)
    private Horaire horaire;

    @Column(name = "nb_surveillants_necessaires")
    private Integer nbSurveillantsNecessaires;

    @JsonIgnore
    @OneToMany(mappedBy = "seance")
    private List<EnseignantSeance> enseignantSeances;

    public Seance() {
    }

    public Integer getIdSeance() {
        return idSeance;
    }

    public void setIdSeance(Integer idSeance) {
        this.idSeance = idSeance;
    }

    public LocalDate getDateSeance() {
        return dateSeance;
    }

    public void setDateSeance(LocalDate dateSeance) {
        this.dateSeance = dateSeance;
    }

    public Horaire getHoraire() {
        return horaire;
    }

    public void setHoraire(Horaire horaire) {
        this.horaire = horaire;
    }

    public Integer getNbSurveillantsNecessaires() {
        return nbSurveillantsNecessaires;
    }

    public void setNbSurveillantsNecessaires(Integer nbSurveillantsNecessaires) {
        this.nbSurveillantsNecessaires = nbSurveillantsNecessaires;
    }

    public List<EnseignantSeance> getEnseignantSeances() {
        return enseignantSeances;
    }

    public void setEnseignantSeances(List<EnseignantSeance> enseignantSeances) {
        this.enseignantSeances = enseignantSeances;
    }
    
    public void setMatieres(Set<Matiere> matieres) 
    { this.matieres = matieres; }
    
 // Dans Seance.java

 // Assure-toi que tu as bien :
    
    @ManyToMany
    @JoinTable(
        name = "enseignant_matieres",
        joinColumns = @JoinColumn(name = "enseignant_id"),
        inverseJoinColumns = @JoinColumn(name = "matiere_id")
    )
  private Set<Matiere> matieres;

 public int calculerN() {
     if (matieres == null || matieres.isEmpty()) {
         return 0;
     }

     int sommePaquets = matieres.stream()
             .mapToInt(Matiere::getNbPaquets)
             .sum();

     double m = sommePaquets * 1.5;
     return (int) m; // 15 * 1.5 = 22.5 → 22
 }

}
