package com.example.jpa.Service;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.jpa.DTO.UserRequest;
import com.example.jpa.Entity.User;
import com.example.jpa.Repository.UserRepository;

@Service
public class UserService {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.passwordEncoder = passwordEncoder;
		this.userRepository = userRepository;
	}
	public ResponseEntity<?> createUser(UserRequest userRequest) {
		// TODO Auto-generated method stub
		Optional<User> existingUser = userRepository.findByUsername(userRequest.getUsername());
		if(existingUser.isPresent()){
			return ResponseEntity
					.status(HttpStatus.CONFLICT)
					.body("Username already taken ! ");
		}
		
		User user = new User();
		user.setUsername(userRequest.getUsername());
		user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
		user.setRole(userRequest.getRole());
		
		userRepository.save(user);
		
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body("New User Created");
		
	}

}