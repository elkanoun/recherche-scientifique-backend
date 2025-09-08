package uh2c.nibras.ms_production_scientifique.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uh2c.nibras.ms_production_scientifique.enums.*;

import java.util.Date;

@Entity
@Table(name = "projets", schema = "production-scientifique_service")
@Data @NoArgsConstructor @AllArgsConstructor
public class Projet {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;
    private String intitule;
    private ThematiqueProjet thematique;
    private TypeOrganisme typeOrganisme;
    private Date dateDebut;
    private Date dateFin;
    private String description;
    private String document;
    private TypeDocumentProjet typeDocument;
    private String statut;
    private String docteurs;
    private Date dateDecision;
    private String decision;
    private String typologie;
    private Date dateSoumission;
    private String duree;
    private EtatDelaiProjet delai;
    private String responsable;
    private String statutAvancement;
    private Float avancement;
    private String statutProgrammeEmploi;
    private String raison;

    @ManyToOne
    @JoinColumn(name = "id_programme_recherche")
    private ProgrammeRecherche programmeRecherche;

    @ManyToOne
    @JoinColumn(name = "id_appel_projet")
    private AppelProjet appelProjet;

    @OneToOne
    private Convention convention;

}
