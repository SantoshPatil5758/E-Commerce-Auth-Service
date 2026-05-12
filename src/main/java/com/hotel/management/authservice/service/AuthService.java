package com.hotel.management.authservice.service;

import java.util.List;

import com.hotel.management.authservice.dto.AuthResponse;
import com.hotel.management.authservice.dto.LoginRequest;
import com.hotel.management.authservice.dto.RegisterRequest;
import com.hotel.management.authservice.dto.UserPatchRequest;
import com.hotel.management.authservice.dto.UserResponse;

public interface AuthService {
	String register(RegisterRequest request);

	AuthResponse login(LoginRequest request);

	List<UserResponse> getAllUsers();

	UserResponse getUserById(Long id);

	UserResponse updateUser(Long id, RegisterRequest request);

	String deleteUserById(Long id);

	UserResponse patchUser(Long id, UserPatchRequest request);

}
