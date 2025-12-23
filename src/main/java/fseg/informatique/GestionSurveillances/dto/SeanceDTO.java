package fseg.informatique.GestionSurveillances.dto;

import java.time.LocalDate;

public class SeanceDTO {

    private Integer idSeance;
    private LocalDate dateSeance;
    private Integer idHoraire;                 // référence à Horaire
    private Integer nbSurveillantsNecessaires;

    public SeanceDTO() {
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

    public Integer getIdHoraire() {
        return idHoraire;
    }

    public void setIdHoraire(Integer idHoraire) {
        this.idHoraire = idHoraire;
    }

    public Integer getNbSurveillantsNecessaires() {
        return nbSurveillantsNecessaires;
    }

    public void setNbSurveillantsNecessaires(Integer nbSurveillantsNecessaires) {
        this.nbSurveillantsNecessaires = nbSurveillantsNecessaires;
    }
}
