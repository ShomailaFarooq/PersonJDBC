package com.demo.exceptions;

public class PersonsNotAddedException extends Exception {

	public PersonsNotAddedException() {
		super();
		
	}

	public PersonsNotAddedException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		
	}

	public PersonsNotAddedException(String message, Throwable cause) {
		super(message, cause);
		
	}

	public PersonsNotAddedException(String message) {
		super(message);
		
	}

	public PersonsNotAddedException(Throwable cause) {
		super(cause);
		
	}
	

}
