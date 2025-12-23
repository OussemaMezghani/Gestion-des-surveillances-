package fseg.informatique.GestionSurveillances.dto;

public class GradeDTO {

    private Integer idGrade;
    private Integer grade;
    private Integer chargeSurveillance;

    public GradeDTO() {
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
}
