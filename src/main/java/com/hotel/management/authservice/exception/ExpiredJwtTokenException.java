package com.hotel.management.authservice.exception;

public class ExpiredJwtTokenException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 7872813948714126778L;

	public ExpiredJwtTokenException(String message) {
		super(message);
	}
}
