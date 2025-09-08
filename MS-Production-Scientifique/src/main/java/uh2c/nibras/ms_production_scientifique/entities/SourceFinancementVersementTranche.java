package uh2c.nibras.ms_production_scientifique.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "sources_financements_versement_tranches", schema = "production-scientifique_service")
@Data @NoArgsConstructor @AllArgsConstructor
public class SourceFinancementVersementTranche {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String source;
    private String numeroTransaction;
    private Double montant;
    private Date dateTransaction;
}
