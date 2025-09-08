package uh2c.nibras.ms_production_scientifique.exceptions;

import lombok.Getter;

public enum ErrorCodes {
	
	/*Publication(1000)*/
	Publication_NOT_FOUND(1000),
	Publication_NOT_VALID(1001),

	/*Communication(1000)*/
	Communication_NOT_FOUND(2000),
	Communication_NOT_VALID(2001),
    
	/*other entity(3000)*/
	//other entity
	
	;

	@Getter
	private int code;

	private ErrorCodes(int code) {
		this.code = code;
	}




}
