package com.hotel.management.authservice.exception;

public class UserAlreadyExistsException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = -5044182470303923492L;

	public UserAlreadyExistsException(String message) {
		super(message);
	}
}
