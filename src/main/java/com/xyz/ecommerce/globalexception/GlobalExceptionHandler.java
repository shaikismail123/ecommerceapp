package com.xyz.ecommerce.globalexception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.xyz.ecommerce.dto.ApplicationConstants;
import com.xyz.ecommerce.dto.Response;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(CustomerIdNotFoundException.class)
	public ResponseEntity<Response> handleCustomerNotFound(CustomerIdNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(Response.builder().status(ApplicationConstants.STATUSFAILURE).message(ex.getMessage())
						.code(ApplicationConstants.FAILURECODE).build());
	}

	@ExceptionHandler(TransactionFailureException.class)
	public ResponseEntity<Response> transactionFailureException(CustomerIdNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(Response.builder().status(ApplicationConstants.STATUSFAILURE).message(ex.getMessage())
						.code(ApplicationConstants.FAILURECODE).build());
	}

	@ExceptionHandler(AccountNumberDoesNotExistException.class)
	public ResponseEntity<Response> transactionFailureException(AccountNumberDoesNotExistException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(Response.builder().status(ApplicationConstants.STATUSFAILURE).message(ex.getMessage())
						.code(ApplicationConstants.FAILURECODE).build());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
		Map<String, String> errors = new HashMap<>();
		ex.getBindingResult().getFieldErrors().forEach(error -> {
			errors.put(error.getField(), error.getDefaultMessage());
		});
		return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	}

}