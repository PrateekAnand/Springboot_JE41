package com.javaexpress.exception;


import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ErrorAPI> handleException(UserNotFoundException ex) {
		log.error("User Not Found Exception {}",ex.getMessage());
		
		ErrorAPI errorAPI=new ErrorAPI();
		errorAPI.setLocalDateTime(LocalDateTime.now());
		errorAPI.setMessage(ex.getMessage());
		errorAPI.setErrorString("Validation Error");
		errorAPI.setStatus(HttpStatus.BAD_REQUEST.getReasonPhrase());
		
		return new ResponseEntity<>(errorAPI, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorAPI> handleException(Exception ex) {
		log.error("Internal Server Error {} ",ex.getMessage());

		ErrorAPI errorAPI=new ErrorAPI();
		errorAPI.setLocalDateTime(LocalDateTime.now());
		errorAPI.setMessage(ex.getMessage());
		errorAPI.setErrorString("Something went wrong, please check logs for more information");
		errorAPI.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
		
		return new ResponseEntity<>(errorAPI, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorAPI> handleException(MethodArgumentNotValidException ex) {
		
		log.error("Method Argument Not Valid Exception {}",ex.getMessage());
		String errors =ex.getBindingResult()
							.getFieldErrors()
							.stream()
							.map(o->o.getField()+" : "+o.getDefaultMessage())
							.collect(Collectors.joining(", "));
		
		ErrorAPI errorAPI=new ErrorAPI();
		errorAPI.setLocalDateTime(LocalDateTime.now());
		errorAPI.setMessage(errors);
		errorAPI.setErrorString("Client side Validation Error");
		errorAPI.setStatus(HttpStatus.BAD_REQUEST.getReasonPhrase());
		
		return new ResponseEntity<>(errorAPI, HttpStatus.BAD_REQUEST);
		
	}
	
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorAPI> handleException(HttpMessageNotReadableException ex) {
		log.error("HttpMessageNotReadableException Exception {} ",ex.getMessage());

		ErrorAPI errorAPI=new ErrorAPI();
		errorAPI.setLocalDateTime(LocalDateTime.now());
		errorAPI.setMessage(ex.getMessage());
		errorAPI.setErrorString("Malformed JSON Data");
		errorAPI.setStatus(HttpStatus.BAD_REQUEST.getReasonPhrase());
		
		return new ResponseEntity<>(errorAPI, HttpStatus.BAD_REQUEST);
	}
}


