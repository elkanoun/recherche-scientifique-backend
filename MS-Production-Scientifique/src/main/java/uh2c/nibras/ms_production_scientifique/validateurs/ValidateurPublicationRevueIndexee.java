package uh2c.nibras.ms_production_scientifique.validateurs;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.springframework.util.StringUtils;
import uh2c.nibras.ms_production_scientifique.dtos.AddPublicationDTO;
import uh2c.nibras.ms_production_scientifique.service.PublicationServiceImpl;

@Component
@AllArgsConstructor
public class ValidateurPublicationRevueIndexee {
	
	private final PublicationServiceImpl publicationServiceImpl;
	private final HttpServletRequest webRequest;
	private final MessageSource messageSource;
	
	//imp method validation add publication
		public List<ValidationMessage> isValid(AddPublicationDTO dto){
			List<ValidationMessage> messages = new ArrayList<>();
			
			if(!StringUtils.hasText(dto.getIntitule())){
	            messages.add(ValidationMessage.builder().field("intitule").message(messageSource.getMessage("form.field.required", null, webRequest.getLocale())).build());
	        }

			if(!StringUtils.hasText(dto.getLibelleRevueJournal())){
				messages.add(ValidationMessage.builder().field("libelleRevueJournal").message(messageSource.getMessage("form.field.required", null, webRequest.getLocale())).build());
			}

			if(!StringUtils.hasText(dto.getIssnRevueJournal())){
				messages.add(ValidationMessage.builder().field("issnRevueJournal").message(messageSource.getMessage("form.field.required", null, webRequest.getLocale())).build());
			}

			if(!StringUtils.hasText(dto.getBaseIndexation().toString())){
				messages.add(ValidationMessage.builder().field("baseIndexation").message(messageSource.getMessage("form.field.required", null, webRequest.getLocale())).build());
			}

			if(Objects.isNull(dto.getDate())){
				messages.add(ValidationMessage.builder().field("date").message(messageSource.getMessage("form.field.required", null, webRequest.getLocale())).build());
			}

			if(!StringUtils.hasText(dto.getTranche().toString())){
				messages.add(ValidationMessage.builder().field("tranche").message(messageSource.getMessage("form.field.required", null, webRequest.getLocale())).build());
			}

			if(!StringUtils.hasText(dto.getLien())){
				messages.add(ValidationMessage.builder().field("lien").message(messageSource.getMessage("form.field.required", null, webRequest.getLocale())).build());
			}

			if(!StringUtils.hasText(dto.getJustificatif())){ 	//to voir upload+dowload!
				messages.add(ValidationMessage.builder().field("justificatif").message(messageSource.getMessage("form.field.required", null, webRequest.getLocale())).build());
			}






			return messages;
		}

}
