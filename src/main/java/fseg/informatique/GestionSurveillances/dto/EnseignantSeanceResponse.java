package fseg.informatique.GestionSurveillances.dto;

import fseg.informatique.GestionSurveillances.entity.Enseignant;
import fseg.informatique.GestionSurveillances.entity.Seance;

public class EnseignantSeanceResponse {

    private Integer idEnseignantSeance;

    private Enseignant enseignant;

    private Seance seance;

    private Integer priorite;

    private String statut;

    public EnseignantSeanceResponse() {
    }
    public EnseignantSeanceResponse(Enseignant ens, Integer prior) {
    	this.enseignant = ens;
    	this.priorite = prior;
    }
    public Integer getIdEnseignantSeance() {
        return idEnseignantSeance;
    }

    public void setIdEnseignantSeance(Integer idEnseignantSeance) {
        this.idEnseignantSeance = idEnseignantSeance;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(Enseignant enseignant) {
        this.enseignant = enseignant;
    }

    public Seance getSeance() {
        return seance;
    }

    public void setSeance(Seance seance) {
        this.seance = seance;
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
