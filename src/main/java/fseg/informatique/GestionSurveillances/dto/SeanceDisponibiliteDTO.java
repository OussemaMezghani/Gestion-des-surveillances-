package fseg.informatique.GestionSurveillances.dto;

public class SeanceDisponibiliteDTO {

    private Integer idSeance;
    private String dateSeance;               // ex: "2025-12-08"
    private String horaire;                  // ex: "08:30-10:30"
    private Integer sommePaquets;            // somme des paquets des matières
    private Integer nbSurveillantsNecessaires; // m = sommePaquets * 1.5 (arrondi)
    private Integer nbEnseignantsChoisis;    // combien d'enseignants déjà sur cette séance

    public Integer getIdSeance() {
        return idSeance;
    }

    public void setIdSeance(Integer idSeance) {
        this.idSeance = idSeance;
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

    public Integer getSommePaquets() {
        return sommePaquets;
    }

    public void setSommePaquets(Integer sommePaquets) {
        this.sommePaquets = sommePaquets;
    }

    public Integer getNbSurveillantsNecessaires() {
        return nbSurveillantsNecessaires;
    }

    public void setNbSurveillantsNecessaires(Integer nbSurveillantsNecessaires) {
        this.nbSurveillantsNecessaires = nbSurveillantsNecessaires;
    }

    public Integer getNbEnseignantsChoisis() {
        return nbEnseignantsChoisis;
    }

    public void setNbEnseignantsChoisis(Integer nbEnseignantsChoisis) {
        this.nbEnseignantsChoisis = nbEnseignantsChoisis;
    }
}
