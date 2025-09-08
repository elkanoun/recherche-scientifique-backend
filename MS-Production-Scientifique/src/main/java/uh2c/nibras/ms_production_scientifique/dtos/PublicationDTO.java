package uh2c.nibras.ms_production_scientifique.dtos;


import lombok.Data;
import uh2c.nibras.ms_production_scientifique.enums.BaseIndexation;
import uh2c.nibras.ms_production_scientifique.enums.TranchePublication;
import uh2c.nibras.ms_production_scientifique.enums.TypePublication;


//@Data
public class PublicationDTO extends ProductionScientifiqueDTO {

    private TypePublication typePublication;  //param request!
    private String libelleRevueJournal;
    private String issnRevueJournal;
    private BaseIndexation baseIndexation;
    private TranchePublication tranche;

    //get and set


    public TypePublication getTypePublication() {
        return typePublication;
    }

    public void setTypePublication(TypePublication typePublication) {
        this.typePublication = typePublication;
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

    public TranchePublication getTranche() {
        return tranche;
    }

    public void setTranche(TranchePublication tranche) {
        this.tranche = tranche;
    }
}
