package com.hotel.management.authservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.management.authservice.dto.AuthResponse;
import com.hotel.management.authservice.dto.LoginRequest;
import com.hotel.management.authservice.dto.RegisterRequest;
import com.hotel.management.authservice.dto.UserPatchRequest;
import com.hotel.management.authservice.dto.UserResponse;
import com.hotel.management.authservice.repository.UserRepository;
import com.hotel.management.authservice.service.AuthService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.extern.slf4j.Slf4j;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/auth")
@SecurityRequirement(name = "bearerAuth")
@Slf4j
public class AuthController {

	private final AuthService authService;

	@Autowired
	private UserRepository userRepository;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/register")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> register(@RequestBody RegisterRequest registerRequest) {
		return ResponseEntity.ok(authService.register(registerRequest));
	}

	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
		return ResponseEntity.ok(authService.login(request));
	}

	@DeleteMapping("/user/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable Long id) {
		authService.deleteUserById(id);
		return ResponseEntity.noContent().build();

	}

	@GetMapping("/auth/allusers")
	public List<UserResponse> getAllUsers() {
		return authService.getAllUsers();
	}

	@GetMapping("/auth/user/{id}")
	public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
		return ResponseEntity.ok(authService.getUserById(id));
	}

	@PutMapping("/user/{id}")
	@PreAuthorize("hasAuthority('ROLE_ADMIN')")
	public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @RequestBody RegisterRequest request) {
		return ResponseEntity.ok(authService.updateUser(id, request));
	}

	@PatchMapping("/user/{id}")
	public ResponseEntity<UserResponse> patchUser(@PathVariable Long id, @RequestBody UserPatchRequest request) {
		UserResponse response = authService.patchUser(id, request);
		return ResponseEntity.ok(response);
	}

}
