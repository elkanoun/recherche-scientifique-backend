package uh2c.nibras.ms_production_scientifique.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uh2c.nibras.ms_production_scientifique.enums.TypeOrganisme;
import uh2c.nibras.ms_production_scientifique.enums.TypeProjet;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name = "gestion_distinctions_prix", schema = "production-scientifique_service")
public class GestionDistinctionPrix extends  ProductionScientifique{

    private TypeProjet typeProjet;
    private String membresAssocies;
    private String evenement;
    private TypeOrganisme typeOrganismePartenaire;
    private String nomOrganismePartenaire;




}
