package uh2c.nibras.ms_production_scientifique.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uh2c.nibras.ms_production_scientifique.enums.SourcePublication;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name = "brevets_droits", schema = "production-scientifique_service")
public class BrevetDroit extends ProductionScientifique{

    private String journalRevue;
    private String resume;
    private SourcePublication source;

}
