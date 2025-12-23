package fseg.informatique.GestionSurveillances.entity;

import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "grade")
public class Grade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_grade")
    private Integer idGrade;

    @Column(name = "grade", nullable = false)
    private Integer grade;

    @Column(name = "charge_surveillance", nullable = false)
    private Integer chargeSurveillance;

    @JsonIgnore
    @OneToMany(mappedBy = "grade")
    private List<Enseignant> enseignants;

    public Grade() {
    }

    public Integer getIdGrade() {
        return idGrade;
    }

    public void setIdGrade(Integer idGrade) {
        this.idGrade = idGrade;
    }

    public Integer getGrade() {
        return grade;
    }

    public void setGrade(Integer grade) {
        this.grade = grade;
    }

    public Integer getChargeSurveillance() {
        return chargeSurveillance;
    }

    public void setChargeSurveillance(Integer chargeSurveillance) {
        this.chargeSurveillance = chargeSurveillance;
    }

    public List<Enseignant> getEnseignants() {
        return enseignants;
    }

    public void setEnseignants(List<Enseignant> enseignants) {
        this.enseignants = enseignants;
    }
}
