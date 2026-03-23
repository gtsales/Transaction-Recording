package luiz.sales.dev.handler;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import luiz.sales.dev.exceptions.BusinessException;
import luiz.sales.dev.exceptions.GeneralResponseException;
import luiz.sales.dev.exceptions.NotFoundException;

@RestControllerAdvice
public class CustomGeneralExceptionHandler {

	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<GeneralResponseException> handleNotFoundException(NotFoundException ex){
		
		return ResponseEntity.status(ex.getStatus()).body(new GeneralResponseException(ex.getMessage(), ex.getStatus()));
	}
	
	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<GeneralResponseException> handleBusinessException(BusinessException ex){
		
		return ResponseEntity.status(ex.getStatus()).body(new GeneralResponseException(ex.getMessage(), ex.getStatus()));
	}
}
