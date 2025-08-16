package com.xyz.ecommerce.globalexception;

public class AccountNumberDoesNotExistException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public AccountNumberDoesNotExistException() {

	}

	public AccountNumberDoesNotExistException(String message) {
		super(message);
	}

}