package uh2c.nibras.ms_production_scientifique.service;

import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.EntityNotFoundException;

public interface IBaseServicesMetier <E> {
	

	Page<E> paginate(Specification<E> specification, Pageable pageable);// 

	Long count(Specification<E> specification); 

	E findById(Long id) throws EntityNotFoundException;// 
	
	E findByCode(String code) throws EntityNotFoundException;

	E save(E entity);// 

	E update(Long id, E entity) throws EntityNotFoundException;// 
	
    E patch(Long id, Map<String, Object> entity);

	void delete(Long id) throws EntityNotFoundException, DataIntegrityViolationException;//
	
	
	
	

}
