package com.hotel.management.authservice.dto;

import java.util.Set;

import com.hotel.management.authservice.entity.Role;

public class UserResponse {
	private Long id;

	private String userName;

	private String email;

	private Long contact;

	private String address;

	private boolean enabled = true;

	private Set<Role> roles;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getContact() {
		return contact;
	}

	public void setContact(Long contact) {
		this.contact = contact;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public Set<Role> getRoles() {
		return roles;
	}

	public void setRoles(Set<Role> roles) {
		this.roles = roles;
	}

	public UserResponse(Long id, String userName, String email, Long contact, String address, boolean enabled,
			Set<Role> roles) {
		super();
		this.id = id;
		this.userName = userName;
		this.email = email;
		this.contact = contact;
		this.address = address;
		this.enabled = enabled;
		this.roles = roles;
	}

}
