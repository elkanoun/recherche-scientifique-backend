package uh2c.nibras.ms_production_scientifique.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "ouvrages", schema = "production-scientifique_service")
public class Ouvrage extends ProductionScientifique{

    private String maisonEdition;
    private String issn;
    private String isbn;




}
