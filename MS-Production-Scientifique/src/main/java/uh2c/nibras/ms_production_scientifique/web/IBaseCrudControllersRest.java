package uh2c.nibras.ms_production_scientifique.web;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import uh2c.nibras.ms_production_scientifique.dtos.ReferentialDTO;
import uh2c.nibras.ms_production_scientifique.searchRequests.BaseSearchRequest;


public interface IBaseCrudControllersRest <M, D, S extends BaseSearchRequest<M>> { //D extends BaseDTO
	
	ResponseEntity<Page<D>> paginate(S searchRequest);
	
	ResponseEntity<List<ReferentialDTO>> autoComplete(S searchRequest);
    
	ResponseEntity<D> find(Long id);
	
	ResponseEntity<D> find(String code); 

	ResponseEntity<D> save(D form); //
	
	ResponseEntity<D> update(Long id, D form);
    
	ResponseEntity<D> patch(Long id, Map<String, Object> form); 
    
	ResponseEntity<Boolean> delete(Long id);

}
