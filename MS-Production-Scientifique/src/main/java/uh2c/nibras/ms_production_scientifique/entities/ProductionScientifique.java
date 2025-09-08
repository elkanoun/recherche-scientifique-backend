package uh2c.nibras.ms_production_scientifique.entities;

import jakarta.persistence.*;

import uh2c.nibras.ms_production_scientifique.enums.CategorieProductionScientifique;
import uh2c.nibras.ms_production_scientifique.enums.EtatValidation;
import uh2c.nibras.ms_production_scientifique.enums.ModePublication;



import java.util.Date;


//@Data
@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS )
public abstract class ProductionScientifique {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private CategorieProductionScientifique categorieProductionScientifique;
    private String intitule;
       private String nomPrenomAuteurs;  //NB: relation avec Member!
       private String nomLabo;           //NB: relation avec LABO!
    private Date date;
    private ModePublication mode;
    private String doi;
    private String orcid;
    private String lien;
    private String justificatif;
    private EtatValidation etatValidation;
    private String commentaireValidation;
    private String nomPrenomExpertValidation;

    //get and set
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CategorieProductionScientifique getCategorieProductionScientifique() {
        return categorieProductionScientifique;
    }

    public void setCategorieProductionScientifique(CategorieProductionScientifique categorieProductionScientifique) {
        this.categorieProductionScientifique = categorieProductionScientifique;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getNomPrenomAuteurs() {
        return nomPrenomAuteurs;
    }

    public void setNomPrenomAuteurs(String nomPrenomAuteurs) {
        this.nomPrenomAuteurs = nomPrenomAuteurs;
    }

    public String getNomLabo() {
        return nomLabo;
    }

    public void setNomLabo(String nomLabo) {
        this.nomLabo = nomLabo;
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

    public String getOrcid() {
        return orcid;
    }

    public void setOrcid(String orcid) {
        this.orcid = orcid;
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

    public EtatValidation getEtatValidation() {
        return etatValidation;
    }

    public void setEtatValidation(EtatValidation etatValidation) {
        this.etatValidation = etatValidation;
    }

    public String getCommentaireValidation() {
        return commentaireValidation;
    }

    public void setCommentaireValidation(String commentaireValidation) {
        this.commentaireValidation = commentaireValidation;
    }

    public String getNomPrenomExpertValidation() {
        return nomPrenomExpertValidation;
    }

    public void setNomPrenomExpertValidation(String nomPrenomExpertValidation) {
        this.nomPrenomExpertValidation = nomPrenomExpertValidation;
    }
}
