package uh2c.nibras.ms_production_scientifique.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class RestExceptionHandler {
	
	//method trait EntityNotFoundException
		@ExceptionHandler(EntityNotFoundException.class)
		public ResponseEntity<ErrorDTO> handleException(EntityNotFoundException exception, WebRequest webRequest){
			final HttpStatus notFound=HttpStatus.NOT_FOUND;


			final ErrorDTO errorDto = ErrorDTO.builder()
					.code(exception.getErrorCode())
					.httpCode(notFound.value())
					.message(exception.getMessage()) //to verify getMessage from EntityNotFoundException
					.build();

			return new ResponseEntity<>(errorDto, notFound);
		}	

		//method trait InvalidEntityException
		@ExceptionHandler(InvalidEntityException.class)
		public ResponseEntity<ErrorDTO> handleException(InvalidEntityException exception, WebRequest webRequest){
			final HttpStatus badRequest = HttpStatus.BAD_REQUEST;


			final ErrorDTO errorDto = ErrorDTO.builder()
					.code(exception.getErrorCode())
					.httpCode(badRequest.value())
					.message(exception.getMessage()) //to verify getMessage from InvalidEntityException
					.errors(exception.getErrors())
					.build();

			return new ResponseEntity<>(errorDto, badRequest);
		}
		
		//exceptions added
		//method trait genericError
		@ExceptionHandler(GenericErrorResponse.class)
	    public ResponseEntity<?> genericError(GenericErrorResponse exception) {
	        Map<String, String> errors = new HashMap<>();
	        errors.put("error", exception.getMessage());
	        return new ResponseEntity<>(errors, exception.getHttpStatus());
	    }
		
		//method trait unauthorizedException
		@ExceptionHandler(UnauthorizedException.class)
	    public ResponseEntity<?> unauthorizedException(UnauthorizedException exception) {
	        Map<String, String> errors = new HashMap<>();
	        errors.put("error", exception.getMessage());
	        return new ResponseEntity<>(errors, HttpStatus.UNAUTHORIZED);
	    }

}
