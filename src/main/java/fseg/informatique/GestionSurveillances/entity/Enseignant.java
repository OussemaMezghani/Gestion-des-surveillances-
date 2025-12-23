package fseg.informatique.GestionSurveillances.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "enseignant")
public class Enseignant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_enseignant")
    private Integer idEnseignant;

    @Column(name = "nom", length = 100, nullable = false)
    private String nom;

    @Column(name = "prenom", length = 100, nullable = false)
    private String prenom;

    @Column(name = "tel", length = 20)
    private String tel;

    @ManyToOne
    @JoinColumn(name = "id_grade", nullable = false)
    private Grade grade;

    // ➜ champs utilisés pour le login
    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "mot_de_passe", nullable = false, length = 255)
    private String motDePasse;

    @JsonIgnore
    @OneToMany(mappedBy = "enseignant")
    private List<EnseignantMatiere> enseignantMatieres;

    @JsonIgnore
    @OneToMany(mappedBy = "enseignant")
    private List<EnseignantSeance> enseignantSeances;

    // --- Constructeur vide obligatoire pour JPA ---
    public Enseignant() {
    }

    // --- Getters / Setters ---

    public Integer getIdEnseignant() {
        return idEnseignant;
    }

    public void setIdEnseignant(Integer idEnseignant) {
        this.idEnseignant = idEnseignant;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public List<EnseignantMatiere> getEnseignantMatieres() {
        return enseignantMatieres;
    }

    public void setEnseignantMatieres(List<EnseignantMatiere> enseignantMatieres) {
        this.enseignantMatieres = enseignantMatieres;
    }

    public List<EnseignantSeance> getEnseignantSeances() {
        return enseignantSeances;
    }

    public void setEnseignantSeances(List<EnseignantSeance> enseignantSeances) {
        this.enseignantSeances = enseignantSeances;
    }
    
 // Dans Enseignant.java

    public int calculerChargeSurveillance(int chargeEnseignement, int nbSeancesDeSesMatieres) {
        // (charge * 1.5) - nb séances de ses matières
        double charge = chargeEnseignement * 1.5 - nbSeancesDeSesMatieres;
        // on retourne un entier (comme dans ton test, 10 * 1.5 - 4 = 11)
        return (int) charge;
    }

}
