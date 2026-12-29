package com.upgrad.UpgradBatch13Springboot.exception;

import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
//Aspect Oriented Programming AOP
@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<String> handleNoSuchElementException(NoSuchElementException ex)
	{ 
			return new ResponseEntity<String>(ex.getMessage()+" GEHUpgradB13",HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<String> handleProductNotFoundException(ProductNotFoundException ex)
	{ 
			return new ResponseEntity<String>(ex.getMessage()+" GEHUpgradB13",HttpStatus.NOT_FOUND);
	}

	

}
