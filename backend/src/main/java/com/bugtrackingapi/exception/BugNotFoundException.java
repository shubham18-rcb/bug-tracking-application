package com.bugtrackingapi.exception;

public class BugNotFoundException extends Exception {

	private static final long serialVersionUID = 5752504067177326005L;

	public BugNotFoundException() {
		super();
		
	}

	public BugNotFoundException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		
	}

	public BugNotFoundException(String message, Throwable cause) {
		super(message, cause);

	}

	public BugNotFoundException(String message) {
		super(message);
		
	}

	public BugNotFoundException(Throwable cause) {
		super(cause);

	}

}
