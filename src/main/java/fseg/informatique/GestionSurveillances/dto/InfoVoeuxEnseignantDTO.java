package fseg.informatique.GestionSurveillances.dto;

import java.util.List;

public class InfoVoeuxEnseignantDTO {

    private Integer idEnseignant;
    private String nom;
    private String prenom;
    private String email;
    private int chargeMax;
    private List<VoeuDTO> voeux;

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getChargeMax() {
        return chargeMax;
    }

    public void setChargeMax(int chargeMax) {
        this.chargeMax = chargeMax;
    }

    public List<VoeuDTO> getVoeux() {
        return voeux;
    }

    public void setVoeux(List<VoeuDTO> voeux) {
        this.voeux = voeux;
    }
}
