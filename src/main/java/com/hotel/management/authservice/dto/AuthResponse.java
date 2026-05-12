package com.hotel.management.authservice.dto;

public class AuthResponse {
	private String token;
	private String tokenType;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getTokenType() {
		return tokenType;
	}

	public void setTokenType(String tokenType) {
		this.tokenType = tokenType;
	}

	public AuthResponse(String token, String tokenType) {
		super();
		this.token = token;
		this.tokenType = tokenType;
	}

}
