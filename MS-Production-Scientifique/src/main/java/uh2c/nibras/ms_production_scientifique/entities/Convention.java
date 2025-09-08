package uh2c.nibras.ms_production_scientifique.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uh2c.nibras.ms_production_scientifique.enums.ModaliteVersement;
import uh2c.nibras.ms_production_scientifique.enums.StatutConvention;

import java.util.Date;


@Entity
@Table(name = "conventions", schema = "production-scientifique_service")
@Data @NoArgsConstructor @AllArgsConstructor
public class Convention {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private StatutConvention statut;
    private Date dateCreation;
    private ModaliteVersement modaliteVersement;  //remplire valeurs enum ModaliteVersement!
    private Integer nombreProjets;
    private Double totalBudget;
    private Integer nombreTranches;
    private Date dateSignature;

    @OneToOne
    private Projet projet;
}
