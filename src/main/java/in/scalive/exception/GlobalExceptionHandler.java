package in.scalive.exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(value=ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFoundExceptions(ResourceNotFoundException ex) {
		ErrorResponse error=new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
		return new ResponseEntity<ErrorResponse>(error,HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(value=ResourceAlreadyExistException.class)
	public ResponseEntity<ErrorResponse> handleUserAlreadyExistException(ResourceAlreadyExistException ex){	
     	ErrorResponse error=new ErrorResponse(HttpStatus.CONFLICT.value(),ex.getMessage());
		return new ResponseEntity<ErrorResponse>(error,HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(value=MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleMethodArgurmentNotValidException(MethodArgumentNotValidException ex){
		Map<String,String> errorsMap=new HashMap<>();
		BindingResult bResult=ex.getBindingResult();
		List<FieldError> fieldErrors = bResult.getFieldErrors();
		for(FieldError error:fieldErrors) {
			errorsMap.put(error.getField(),error.getDefaultMessage());
		}
		return new ResponseEntity<Map<String,String>>(errorsMap,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(value=Exception.class)
	public ResponseEntity<ErrorResponse> handleException(Exception ex){
		ErrorResponse error=new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),ex.getMessage());
		return new ResponseEntity<ErrorResponse>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
