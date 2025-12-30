package com.bugtrackingapi.exception;

public class ReleaseNotFoundException extends Exception{

	private static final long serialVersionUID = 4935659455149581700L;

	public ReleaseNotFoundException() {
		super();
		
	}

	public ReleaseNotFoundException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		
	}

	public ReleaseNotFoundException(String message, Throwable cause) {
		super(message, cause);
		
	}

	public ReleaseNotFoundException(String message) {
		super(message);
		
	}

	public ReleaseNotFoundException(Throwable cause) {
		super(cause);
		// TODO Auto-generated constructor stub
	}
 
}
