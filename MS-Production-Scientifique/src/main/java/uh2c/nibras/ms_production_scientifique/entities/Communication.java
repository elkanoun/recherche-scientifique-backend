package uh2c.nibras.ms_production_scientifique.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uh2c.nibras.ms_production_scientifique.enums.BaseIndexation;
import uh2c.nibras.ms_production_scientifique.enums.TypeCommunication;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name = "communications", schema = "production-scientifique_service")
public class Communication extends ProductionScientifique {

    private TypeCommunication type;
    private String manifestation;
    private String ville;
    private String pays;
    private String lienManifestation;
    private BaseIndexation baseIndexation;


}
