package uh2c.nibras.ms_production_scientifique.mappers;

import lombok.extern.slf4j.Slf4j;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;
import uh2c.nibras.ms_production_scientifique.dtos.PublicationDTO;
import uh2c.nibras.ms_production_scientifique.dtos.ReferentialDTO;
import uh2c.nibras.ms_production_scientifique.entities.Publication;

import java.util.List;

@Slf4j
@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        config = BaseMapperConfiguration.class
		)
public abstract class IPublicationMapper extends BaseMapper<Publication, PublicationDTO> {
	
	@Override
	@Named("toEntity")
	public abstract Publication mapToEntity(PublicationDTO dto);

	@Override
	@Named("toDTO")
	public abstract PublicationDTO mapToDTO(Publication entity);

	@Named("toDTOs")
	@IterableMapping(qualifiedByName = "toDTO")
	public abstract List<PublicationDTO> mapToDTOs(List<Publication> entities);

	@Override
	@Named("toReferential")
	public abstract ReferentialDTO mapToReferential(Publication entity);

}
