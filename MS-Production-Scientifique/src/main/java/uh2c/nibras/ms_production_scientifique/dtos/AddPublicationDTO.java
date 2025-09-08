package uh2c.nibras.ms_production_scientifique.dtos;


import lombok.Data;
import uh2c.nibras.ms_production_scientifique.enums.BaseIndexation;
import uh2c.nibras.ms_production_scientifique.enums.ModePublication;
import uh2c.nibras.ms_production_scientifique.enums.TranchePublication;
import uh2c.nibras.ms_production_scientifique.enums.TypePublication;

import java.util.Date;


//@Data
public class AddPublicationDTO {

      private ModePublication mode;              //param request!
      private TypePublication typePublication;  //param request!
    private String intitule;
    private String libelleRevueJournal;
    private String issnRevueJournal;
    private BaseIndexation baseIndexation;
    private String doi;
    private String orcid;
    private Date date;
    private TranchePublication tranche;
    private String lien;
    private String justificatif;

    //get and set
    public ModePublication getMode() {
        return mode;
    }

    public void setMode(ModePublication mode) {
        this.mode = mode;
    }

    public TypePublication getTypePublication() {
        return typePublication;
    }

    public void setTypePublication(TypePublication typePublication) {
        this.typePublication = typePublication;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getLibelleRevueJournal() {
        return libelleRevueJournal;
    }

    public void setLibelleRevueJournal(String libelleRevueJournal) {
        this.libelleRevueJournal = libelleRevueJournal;
    }

    public String getIssnRevueJournal() {
        return issnRevueJournal;
    }

    public void setIssnRevueJournal(String issnRevueJournal) {
        this.issnRevueJournal = issnRevueJournal;
    }

    public BaseIndexation getBaseIndexation() {
        return baseIndexation;
    }

    public void setBaseIndexation(BaseIndexation baseIndexation) {
        this.baseIndexation = baseIndexation;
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

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public TranchePublication getTranche() {
        return tranche;
    }

    public void setTranche(TranchePublication tranche) {
        this.tranche = tranche;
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
