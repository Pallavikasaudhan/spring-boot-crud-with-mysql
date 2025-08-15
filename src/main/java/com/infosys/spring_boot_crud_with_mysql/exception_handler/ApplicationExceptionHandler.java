package com.infosys.spring_boot_crud_with_mysql.exception_handler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.infosys.spring_boot_crud_with_mysql.exception.ProductPriceNotFoundException;

@ControllerAdvice
public class ApplicationExceptionHandler {

	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> jakartaValidationHandler(MethodArgumentNotValidException exception) {

	    Map<String, String> map = new HashMap<>();

	    List<ObjectError> errors = exception.getBindingResult().getAllErrors();

	    for (ObjectError objectError : errors) {
	        if (objectError instanceof FieldError) {
	            FieldError fieldError = (FieldError) objectError;
	            map.put(fieldError.getField(), fieldError.getDefaultMessage());
	        } else {
	            map.put("error", objectError.getDefaultMessage());
	        }
	    }

	    return ResponseEntity.badRequest().body(map);
	}
	
	
	/* ProductPriceNotFoundException configuration */
	
	@ExceptionHandler(ProductPriceNotFoundException.class)
	public ResponseEntity<String> productPriceNotFoundException(ProductPriceNotFoundException exception){
		
		exception.printStackTrace();
		
		return new ResponseEntity(exception.getMessage(),HttpStatus.NOT_FOUND);
	}

}
