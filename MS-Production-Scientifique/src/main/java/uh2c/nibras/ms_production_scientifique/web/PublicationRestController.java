package uh2c.nibras.ms_production_scientifique.web;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import uh2c.nibras.ms_production_scientifique.dtos.AddPublicationDTO;
import uh2c.nibras.ms_production_scientifique.dtos.PublicationDTO;
import uh2c.nibras.ms_production_scientifique.dtos.ReferentialDTO;
import uh2c.nibras.ms_production_scientifique.entities.Publication;
import uh2c.nibras.ms_production_scientifique.enums.ModePublication;
import uh2c.nibras.ms_production_scientifique.enums.TypePublication;
import uh2c.nibras.ms_production_scientifique.exceptions.EntityNotFoundException;
import uh2c.nibras.ms_production_scientifique.exceptions.ErrorCodes;
import uh2c.nibras.ms_production_scientifique.exceptions.InvalidEntityException;
import uh2c.nibras.ms_production_scientifique.mappers.IAddPublicationMapper;
import uh2c.nibras.ms_production_scientifique.mappers.IPublicationMapper;
import uh2c.nibras.ms_production_scientifique.searchRequests.PublicationSearchRequest;
import uh2c.nibras.ms_production_scientifique.service.PublicationServiceImpl;
import uh2c.nibras.ms_production_scientifique.validateurs.ValidateurPublicationRevueComiteLecture;
import uh2c.nibras.ms_production_scientifique.validateurs.ValidateurPublicationRevueIndexee;
import uh2c.nibras.ms_production_scientifique.validateurs.ValidationMessage;

import java.util.List;
import java.util.Map;
import java.util.Objects;


@RestController
@RequestMapping("publications")
@CrossOrigin("*")
@Slf4j
@AllArgsConstructor
public class PublicationRestController implements IBaseCrudControllersRest <Publication, PublicationDTO, PublicationSearchRequest>{

    private PublicationServiceImpl publicationServiceImpl;

    private IPublicationMapper iPublicationMapper;
    private IAddPublicationMapper iAddPublicationMapper;
    private ValidateurPublicationRevueIndexee validateurPublicationRevueIndexee;
    private ValidateurPublicationRevueComiteLecture validateurPublicationRevueComiteLecture;

    @Override
    public ResponseEntity<Page<PublicationDTO>> paginate(PublicationSearchRequest searchRequest) {
        return null;
    }

    @Override
    public ResponseEntity<List<ReferentialDTO>> autoComplete(PublicationSearchRequest searchRequest) {
        return null;
    }

    @Override
    public ResponseEntity<PublicationDTO> find(Long id) {
        return null;
    }

    @Override
    public ResponseEntity<PublicationDTO> find(String code) {
        return null;
    }

    @Override
    public ResponseEntity<PublicationDTO> save(PublicationDTO form) {
        return null;
    }

    //EndPoint save publication
    @PostMapping("/save")
    public ResponseEntity<PublicationDTO> save(@RequestBody AddPublicationDTO form,
                                               @RequestParam("mode") String mode,
                                               @RequestParam("typePublication") String typePublication) {

        List<ValidationMessage> listeErreurs=null;

        if(Objects.isNull(form)){
            log.warn("L'objet AddPublicationDTO is null!");
            throw new EntityNotFoundException("AddPublicationDTO is null!", ErrorCodes.Publication_NOT_FOUND);
        }
        if(!StringUtils.hasText(typePublication)){
            log.warn("le typePublication est non déterminée!");
            throw new InvalidEntityException("typePublication est requis!", ErrorCodes.Publication_NOT_VALID, listeErreurs);
        }


        try {
            form.setMode(ModePublication.valueOf(mode));
            form.setTypePublication(TypePublication.valueOf(typePublication));
        } catch (IllegalArgumentException e) {
            log.warn("Valeur enum invalide: mode={}, typePublication={}", mode, typePublication);
            throw new InvalidEntityException("Valeurs enum invalides!", ErrorCodes.Publication_NOT_VALID, listeErreurs);
        }

        if(typePublication.equals("PublicationRevueIndexee")){
            listeErreurs=validateurPublicationRevueIndexee.isValid(form);
            if(!listeErreurs.isEmpty()){
                log.warn("L'objet publicationDTO is invalide!");
                throw new InvalidEntityException("L'objet publicationDTO is invalide!", ErrorCodes.Publication_NOT_VALID, listeErreurs);
            }
        }else if(typePublication.equals("PublicationRevueComiteLecture")){
            listeErreurs=validateurPublicationRevueComiteLecture.isValid(form);
            if(!listeErreurs.isEmpty()){
                log.warn("L'objet publicationDTO is invalide!");
                throw new InvalidEntityException("L'objet publicationDTO is invalide!", ErrorCodes.Publication_NOT_VALID, listeErreurs);
            }
        }

        //PublicationDTO publicationDTO=iPublicationMapper.mapToDTO(iAddPublicationMapper.mapToEntity(form));
        // Conversion DTO -> Entity
        Publication publicationEntity = iAddPublicationMapper.mapToEntity(form);
    
        // AJOUT : Sauvegarde en base de données via le service
        Publication savedPublication = publicationServiceImpl.save(publicationEntity);
    
        // Conversion Entity -> DTO pour la réponse
        PublicationDTO publicationDTO = iPublicationMapper.mapToDTO(savedPublication);

        log.info("Publication sauvegardée avec succès: {}", publicationDTO.getIntitule());

        return new ResponseEntity<>(publicationDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<PublicationDTO> update(Long id, PublicationDTO form) {
        return null;
    }

    @Override
    public ResponseEntity<PublicationDTO> patch(Long id, Map<String, Object> form) {
        return null;
    }

    @Override
    public ResponseEntity<Boolean> delete(Long id) {
        return null;
    }
}
