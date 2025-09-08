package uh2c.nibras.ms_production_scientifique.exceptions;


import lombok.Getter;
import uh2c.nibras.ms_production_scientifique.validateurs.ValidationMessage;

import java.util.List;

public class InvalidEntityException extends RuntimeException {
	
	@Getter
	private ErrorCodes errorCode;
	@Getter
	private List<ValidationMessage> errors;
		
		public InvalidEntityException(String message) {
			super(message);
		}
		
		public InvalidEntityException(String message, Throwable cause) {
			super(message, cause);
		}
		
		public InvalidEntityException(String message, Throwable cause, ErrorCodes errorCode) {
			super(message, cause);
			this.errorCode=errorCode;
		}
		
		public InvalidEntityException(String message, ErrorCodes errorCode, List<ValidationMessage> errors) {
			super(message);
			this.errorCode=errorCode;
			this.errors=errors;
		}


}
