package uh2c.nibras.ms_production_scientifique.dtos;



import uh2c.nibras.ms_production_scientifique.enums.ModePublication;
import java.util.Date;



//@Data
public abstract class ProductionScientifiqueDTO {

    //private Long id;
    //private CategorieProductionScientifique categorieProductionScientifique; //param request!
    private String intitule;
       //private String nomPrenomAuteurs;  //param request_nomPrenomAuteurs séparés par virgule!
       // private String nomLabo;           //param request!
    private Date date;
    private ModePublication mode;  //param request!
    private String doi;
    private String ORCID;
    private String lien;
    private String justificatif;

    //private EtatValidation etatValidation;
    //private String commentaireValidation;
    //private String nomPrenomExpertValidation;

    //get and set


    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public ModePublication getMode() {
        return mode;
    }

    public void setMode(ModePublication mode) {
        this.mode = mode;
    }

    public String getDoi() {
        return doi;
    }

    public void setDoi(String doi) {
        this.doi = doi;
    }

    public String getORCID() {
        return ORCID;
    }

    public void setORCID(String ORCID) {
        this.ORCID = ORCID;
    }

    public String getLien() {
        return lien;
    }

    public void setLien(String lien) {
        this.lien = lien;
    }

    public String getJustificatif() {
        return justificatif;
    }

    public void setJustificatif(String justificatif) {
        this.justificatif = justificatif;
    }
}
