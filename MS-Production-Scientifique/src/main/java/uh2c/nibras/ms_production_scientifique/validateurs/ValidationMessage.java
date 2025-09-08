package uh2c.nibras.ms_production_scientifique.validateurs;

import lombok.Builder;
import lombok.Data;

@Data @Builder
public class ValidationMessage {
	
	private String field;
    private String message;

}
