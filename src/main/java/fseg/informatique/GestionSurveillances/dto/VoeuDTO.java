package fseg.informatique.GestionSurveillances.dto;

public class VoeuDTO {

    private Integer idEnseignantSeance;
    private String dateSeance;
    private String horaire;
    private Integer priorite;
    private String statut;

    public Integer getIdEnseignantSeance() {
        return idEnseignantSeance;
    }

    public void setIdEnseignantSeance(Integer idEnseignantSeance) {
        this.idEnseignantSeance = idEnseignantSeance;
    }

    public String getDateSeance() {
        return dateSeance;
    }

    public void setDateSeance(String dateSeance) {
        this.dateSeance = dateSeance;
    }

    public String getHoraire() {
        return horaire;
    }

    public void setHoraire(String horaire) {
        this.horaire = horaire;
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
