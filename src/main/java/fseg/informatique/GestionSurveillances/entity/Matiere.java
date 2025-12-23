package fseg.informatique.GestionSurveillances.entity;

import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "matiere")
public class Matiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_matiere")
    private Integer idMatiere;

    @Column(name = "nom_matiere", length = 150, nullable = false)
    private String nomMatiere;

    @Column(name = "nb_paquets")
    private Integer nbPaquets;

    @JsonIgnore
    @OneToMany(mappedBy = "matiere")
    private List<EnseignantMatiere> enseignantMatieres;

    public Matiere() {
    }

    public Integer getIdMatiere() {
        return idMatiere;
    }

    public void setIdMatiere(Integer idMatiere) {
        this.idMatiere = idMatiere;
    }

    public String getNomMatiere() {
        return nomMatiere;
    }

    public void setNomMatiere(String nomMatiere) {
        this.nomMatiere = nomMatiere;
    }

    public Integer getNbPaquets() {
        return nbPaquets;
    }

    public void setNbPaquets(Integer nbPaquets) {
        this.nbPaquets = nbPaquets;
    }

    public List<EnseignantMatiere> getEnseignantMatieres() {
        return enseignantMatieres;
    }

    public void setEnseignantMatieres(List<EnseignantMatiere> enseignantMatieres) {
        this.enseignantMatieres = enseignantMatieres;
    }
    
    

    

}
