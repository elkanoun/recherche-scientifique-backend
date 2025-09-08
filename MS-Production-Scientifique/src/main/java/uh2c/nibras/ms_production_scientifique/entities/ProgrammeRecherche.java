package uh2c.nibras.ms_production_scientifique.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uh2c.nibras.ms_production_scientifique.enums.OrganismeProjet;
import uh2c.nibras.ms_production_scientifique.enums.SourceFinancementProgrammeRecherche;
import uh2c.nibras.ms_production_scientifique.enums.StatutProgrammeRecherche;
import uh2c.nibras.ms_production_scientifique.enums.TypeCreation;

import java.util.Date;
import java.util.List;




@Entity
@Table(name = "programmes_recherche", schema = "production-scientifique_service")
@Data @NoArgsConstructor @AllArgsConstructor
public class ProgrammeRecherche {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String nom;
    private OrganismeProjet organisme;
    private Date dateOuverture;
    private Date dateFin;
    private Double budget;
    private Integer nombreProjets;
    private String description;
    private List<String> objectifs;
    private StatutProgrammeRecherche statutProgrammeRecherche;
    private List<String> critaires;
    private List<String> documents;
    private TypeCreation type;

    private List<SourceFinancementProgrammeRecherche> sourcesFinancements;

    @OneToMany(fetch = FetchType.LAZY)
    private List<Projet> projets;



}
