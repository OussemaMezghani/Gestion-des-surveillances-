package fseg.informatique.GestionSurveillances.dto;

public class MatiereDTO {

    private Integer idMatiere;
    private String nomMatiere;
    private Integer nbPaquets;

    public MatiereDTO() {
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
}
