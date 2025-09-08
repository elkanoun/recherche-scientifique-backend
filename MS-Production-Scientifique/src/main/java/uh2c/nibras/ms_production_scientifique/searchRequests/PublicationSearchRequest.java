package uh2c.nibras.ms_production_scientifique.searchRequests;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;


import jakarta.persistence.criteria.Predicate;
import lombok.Data;
import lombok.EqualsAndHashCode;
import uh2c.nibras.ms_production_scientifique.entities.Publication;

@Data 
@EqualsAndHashCode(callSuper = true)
public class PublicationSearchRequest extends BaseSearchRequest<Publication> {
	
	/*critaires requestSearch*/
	private String label; //intitule

	@Override
	public Specification<Publication> getSearchSpecification() {
		return (root, query, criteriaBuilder) -> {
			List<Predicate> predicates = new ArrayList<>();
			
			if(Objects.nonNull(this.getId())) {
				predicates.add(criteriaBuilder.equal(root.get("id"), this.getId()));
			}
			
			if(StringUtils.hasLength(this.getLabel())) {
				predicates.add(criteriaBuilder.like(root.get("intitule"), "%" + this.getLabel() + "%"));
			}
				
			return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
		};
				
	}

}
