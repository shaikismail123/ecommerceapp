package com.xyz.ecommerce.globalexception;

public class CustomerIdNotFoundException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CustomerIdNotFoundException() {

	}

	public CustomerIdNotFoundException(String message) {
		super(message);
	}
}
