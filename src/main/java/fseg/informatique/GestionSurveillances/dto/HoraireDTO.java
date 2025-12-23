package fseg.informatique.GestionSurveillances.dto;

import java.time.LocalTime;

public class HoraireDTO {

    private Integer idHoraire;
    private LocalTime heureDebut;
    private LocalTime heureFin;

    public HoraireDTO() {
    }

    public Integer getIdHoraire() {
        return idHoraire;
    }

    public void setIdHoraire(Integer idHoraire) {
        this.idHoraire = idHoraire;
    }

    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }

    public LocalTime getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(LocalTime heureFin) {
        this.heureFin = heureFin;
    }
}
