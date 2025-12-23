// src/main/java/fseg/informatique/GestionSurveillances/dto/VoeuRequest.java
package fseg.informatique.GestionSurveillances.dto;

public class VoeuRequest {

    private Integer idEnseignant;
    private Integer idSeance;
    private Integer priorite;

    public Integer getIdEnseignant() {
        return idEnseignant;
    }

    public void setIdEnseignant(Integer idEnseignant) {
        this.idEnseignant = idEnseignant;
    }

    public Integer getIdSeance() {
        return idSeance;
    }

    public void setIdSeance(Integer idSeance) {
        this.idSeance = idSeance;
    }

    public Integer getPriorite() {
        return priorite;
    }

    public void setPriorite(Integer priorite) {
        this.priorite = priorite;
    }
}
