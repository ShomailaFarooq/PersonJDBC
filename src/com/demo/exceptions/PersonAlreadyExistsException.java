package com.demo.exceptions;

public class PersonAlreadyExistsException extends Exception {

	public PersonAlreadyExistsException() {
		super();
		
	}

	public PersonAlreadyExistsException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		
	}

	public PersonAlreadyExistsException(String message, Throwable cause) {
		super(message, cause);
		
	}

	public PersonAlreadyExistsException(String message) {
		super(message);
		
	}

	public PersonAlreadyExistsException(Throwable cause) {
		super(cause);
		
	}
	

}
