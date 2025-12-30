package com.bugtrackingapi.exception;

public class ApplicationNotFoundException extends Exception {

	private static final long serialVersionUID = 6454494518761140845L;

	public ApplicationNotFoundException() {
		super();
		
	}

	public ApplicationNotFoundException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		
	}

	public ApplicationNotFoundException(String message, Throwable cause) {
		super(message, cause);
		
	}

	public ApplicationNotFoundException(String message) {
		super(message);
		
	}

	public ApplicationNotFoundException(Throwable cause) {
		super(cause);
		// TODO Auto-generated constructor stub
	}

}
