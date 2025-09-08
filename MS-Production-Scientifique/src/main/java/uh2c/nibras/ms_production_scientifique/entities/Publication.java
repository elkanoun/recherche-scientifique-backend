package uh2c.nibras.ms_production_scientifique.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import uh2c.nibras.ms_production_scientifique.enums.BaseIndexation;
import uh2c.nibras.ms_production_scientifique.enums.TranchePublication;
import uh2c.nibras.ms_production_scientifique.enums.TypePublication;

@Entity
@Table(name = "publications", schema = "production-scientifique_service")
//@Data
//@NoArgsConstructor @AllArgsConstructor
public class Publication extends ProductionScientifique{

    private TypePublication typePublication;
    private String libelleRevueJournal;
    private String issnRevueJournal;
    private BaseIndexation baseIndexation;
    private TranchePublication tranche;

    //constructors
    public Publication(){
        super();
    }

    public Publication(TypePublication typePublication, String libelleRevueJournal, String issnRevueJournal, BaseIndexation baseIndexation, TranchePublication tranche) {
        this.typePublication = typePublication;
        this.libelleRevueJournal = libelleRevueJournal;
        this.issnRevueJournal = issnRevueJournal;
        this.baseIndexation = baseIndexation;
        this.tranche = tranche;
    }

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
