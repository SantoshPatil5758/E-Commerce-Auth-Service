package com.hotel.management.authservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hotel.management.authservice.dto.AuthResponse;
import com.hotel.management.authservice.dto.LoginRequest;
import com.hotel.management.authservice.dto.RegisterRequest;
import com.hotel.management.authservice.dto.UserPatchRequest;
import com.hotel.management.authservice.dto.UserResponse;
import com.hotel.management.authservice.entity.User;
import com.hotel.management.authservice.exception.UserAlreadyExistsException;
import com.hotel.management.authservice.repository.UserRepository;
import com.hotel.management.authservice.util.JwtUtil;

@Service
public class AuthServiceImpl implements AuthService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private JwtUtil jwtUtil;

	@Override
	public String register(RegisterRequest request) {

		if (userRepository.existsByUserName(request.getUserName())) {
			throw new UserAlreadyExistsException("User already exists with username: " + request.getUserName());
		}

		User user = new User();
		user.setUserName(request.getUserName());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setEmail(request.getEmail());
		user.setContact(request.getContact());
		user.setAddress(request.getAddress());
		user.setRoles(request.getRoles());
		user.setEnabled(true);

		userRepository.save(user);
		return "User Register Successfully";
	}

	@Override
	public AuthResponse login(LoginRequest request) {

		User user = userRepository.findByUserName(request.getUserName())
				.orElseThrow(() -> new RuntimeException("User Not Found"));

		if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid Credentials");
		}

		String token = jwtUtil.generateToken(user.getUserName(), user.getRoles());

		return new AuthResponse(token, "Bearer");
	}

	@Override
	public List<UserResponse> getAllUsers() {
		return userRepository
				.findAll().stream().map(user -> new UserResponse(user.getId(), user.getUserName(), user.getEmail(),
						user.getContact(), user.getAddress(), user.isEnabled(), user.getRoles()))
				.collect(Collectors.toList());
	}

	@Override
	public UserResponse getUserById(Long id) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User not found with id: " + id));

		return new UserResponse(user.getId(), user.getUserName(), user.getEmail(), user.getContact(), user.getAddress(),
				user.isEnabled(), user.getRoles());
	}

	@Override
	public UserResponse updateUser(Long id, RegisterRequest request) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User not found with id: " + id));

		user.setUserName(request.getUserName());
		user.setEmail(request.getEmail());
		user.setContact(request.getContact());
		user.setAddress(request.getAddress());
		user.setRoles(request.getRoles());

		if (request.getPassword() != null && !request.getPassword().isEmpty()) {
			user.setPassword(passwordEncoder.encode(request.getPassword()));
		}

		userRepository.save(user);

		return new UserResponse(user.getId(), user.getUserName(), user.getEmail(), user.getContact(), user.getAddress(),
				user.isEnabled(), user.getRoles());
	}

	@Override
	public String deleteUserById(Long id) {
		if (!userRepository.existsById(id)) {
			throw new RuntimeException("user not found in auth service");
		}
		userRepository.deleteById(id);
		return "User Deleted Successfully";
	}

	@Override
	public UserResponse patchUser(Long id, UserPatchRequest request) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User not found with id: " + id));

		if (request.getUserName() != null) {
			user.setUserName(request.getUserName());
		}
		if (request.getRoles() != null) {
			user.setRoles(request.getRoles());
		}
		if (request.getEmail() != null) {
			user.setEmail(request.getEmail());
		}
		if (request.getAddress() != null) {
			user.setAddress(request.getAddress());
		}
		if (request.getContact() != null) {
			user.setContact(request.getContact());
		}
		if (request.getEnabled() != null) {
			user.setEnabled(request.getEnabled());
		}

		User updatedUser = userRepository.save(user);
		return new UserResponse(user.getId(), user.getUserName(), user.getEmail(), user.getContact(), user.getAddress(),
				user.isEnabled(), user.getRoles());
	}

}
