// fseg.informatique.GestionSurveillances.dto.LoginResponse
package fseg.informatique.GestionSurveillances.dto;

public class LoginResponse {
    private Integer idEnseignant;
    private String nom;
    private String prenom;
    private String email;

    public LoginResponse() {}

    public LoginResponse(Integer idEnseignant, String nom, String prenom, String email) {
        this.idEnseignant = idEnseignant;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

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
}
