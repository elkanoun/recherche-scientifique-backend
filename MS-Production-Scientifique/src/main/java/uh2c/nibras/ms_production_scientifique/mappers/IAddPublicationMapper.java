package uh2c.nibras.ms_production_scientifique.mappers;

import lombok.extern.slf4j.Slf4j;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;
import uh2c.nibras.ms_production_scientifique.dtos.AddPublicationDTO;
import uh2c.nibras.ms_production_scientifique.dtos.ReferentialDTO;
import uh2c.nibras.ms_production_scientifique.entities.Publication;

import java.util.List;

@Slf4j
@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        config = BaseMapperConfiguration.class
		)
public abstract class IAddPublicationMapper extends BaseMapper<Publication, AddPublicationDTO> {
	
	@Override
	@Named("toEntity")
	public abstract Publication mapToEntity(AddPublicationDTO dto);

	@Override
	@Named("toDTO")
	public abstract AddPublicationDTO mapToDTO(Publication entity);

	@Named("toDTOs")
	@IterableMapping(qualifiedByName = "toDTO")
	public abstract List<AddPublicationDTO> mapToDTOs(List<Publication> entities);

	@Override
	@Named("toReferential")
	public abstract ReferentialDTO mapToReferential(Publication entity);

}
