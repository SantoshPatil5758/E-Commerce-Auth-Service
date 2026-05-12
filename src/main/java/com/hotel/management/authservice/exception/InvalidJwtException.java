package com.hotel.management.authservice.exception;

public class InvalidJwtException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 6113824232939720105L;

	public InvalidJwtException(String message) {
		super(message);
	}
}
