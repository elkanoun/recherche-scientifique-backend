package uh2c.nibras.ms_production_scientifique.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name = "revues_bibliographiques", schema = "production-scientifique_service")
public class RevueBibliographique extends ProductionScientifique{

    private String journalRevue;
    private String resume;

}
