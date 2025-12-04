package com.sprinbootgroomingforredberyl;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
	@ExceptionHandler(IdNotFoundException.class)
	public String handleIdException(IdNotFoundException exception) {
		return exception.getMessage();
	}
	
	@ExceptionHandler(Exception.class)
	public String getException(Exception e) {
		System.out.println("Exception Handling");
		return e.getMessage();
	}
}
