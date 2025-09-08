package uh2c.nibras.ms_production_scientifique.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uh2c.nibras.ms_production_scientifique.entities.Publication;
import uh2c.nibras.ms_production_scientifique.repositories.PublicationRepository;

import java.util.Map;

@Service
@Slf4j
@AllArgsConstructor
public class PublicationServiceImpl implements IBaseServicesMetier <Publication>{

    private PublicationRepository publicationRepository;

    @Override
    public Page<Publication> paginate(Specification<Publication> specification, Pageable pageable) {
        return null;
    }

    @Override
    public Long count(Specification<Publication> specification) {
        return null;
    }

    @Override
    public Publication findById(Long id) throws EntityNotFoundException {
        return null;
    }

    @Override
    public Publication findByCode(String code) throws EntityNotFoundException {
        return null;
    }

    //method save publication
    @Override
    @Transactional(readOnly = false)
    public Publication save(Publication entity) {
        // Validation métier si nécessaire
        log.info("Sauvegarde de la publication: {}", entity.getIntitule());

        // Sauvegarde en base
        Publication savedPublication = publicationRepository.save(entity);

        log.info("Publication sauvegardée avec ID: {}", savedPublication.getId());
        return savedPublication;
    }

    @Override
    public Publication update(Long id, Publication entity) throws EntityNotFoundException {
        return null;
    }

    @Override
    public Publication patch(Long id, Map<String, Object> entity) {
        return null;
    }

    @Override
    public void delete(Long id) throws EntityNotFoundException, DataIntegrityViolationException {

    }
}
