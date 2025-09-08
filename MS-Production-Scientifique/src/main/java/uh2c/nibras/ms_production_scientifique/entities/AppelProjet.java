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
@Table(name = "appels_projets", schema = "production-scientifique_service")
@Data @NoArgsConstructor @AllArgsConstructor
public class AppelProjet {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;
    @PrimaryKeyJoinColumn(name = "id_appel_projet")
    private String idAppelProjet;
    private String titre;
    private String programme;
    private OrganismeProjet organisme;
    private Date dateOuverture;
    private Date dateLimite;
    private String description;
    private Double budget;
    private Integer nombreProjetsAttendud;
    private List<String> critaires;
    private List<String> documents;
    private StatutProgrammeRecherche statutProgrammeRecherche;
    private TypeCreation type;

    private List<SourceFinancementProgrammeRecherche> sourcesFinancements;

    @OneToMany(fetch = FetchType.LAZY)
    private List<Projet> projets;



}
