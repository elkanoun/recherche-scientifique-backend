package uh2c.nibras.ms_production_scientifique.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uh2c.nibras.ms_production_scientifique.enums.SourcePublication;



@Data @NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name = "publications_distinctions_prix", schema = "production-scientifique_service")
public class PublicationDistinctionPrix extends  ProductionScientifique{

    private String journalRevenu;
    private SourcePublication source;
    private String resume;





}
