package com.xyz.ecommerce.globalexception;

public class TransactionFailureException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public TransactionFailureException() {

	}

	public TransactionFailureException(String error) {
		super(error);

	}

}