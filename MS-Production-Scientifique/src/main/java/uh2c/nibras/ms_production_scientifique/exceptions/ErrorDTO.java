package uh2c.nibras.ms_production_scientifique.exceptions;

import java.util.ArrayList;
import java.util.List;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uh2c.nibras.ms_production_scientifique.validateurs.ValidationMessage;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ErrorDTO {
	
	private Integer httpCode;
	private ErrorCodes code;
	private String message;
	private List<ValidationMessage> errors=new ArrayList<>();


}
