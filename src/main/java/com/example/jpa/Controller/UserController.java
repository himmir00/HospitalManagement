package com.example.jpa.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.jpa.DTO.UserRequest;
import com.example.jpa.Enum.Role;
import com.example.jpa.Service.UserService;

@RestController
public class UserController {
	private final UserService userService;
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@PostMapping("/register/patient")
	public ResponseEntity<?> createPatient(@RequestBody UserRequest userRequest){
		userRequest.setRole(Role.ROLE_PATIENT);
		return userService.createUser(userRequest);
	}
	
	@PostMapping("/register/doctor")
	public ResponseEntity<?> createDoctor(@RequestBody UserRequest userRequest){
		userRequest.setRole(Role.ROLE_DOCTOR);
		return userService.createUser(userRequest);
	}
	
	@PostMapping("/register/admin")
	public ResponseEntity<?> createAdmin(@RequestBody UserRequest userRequest){
		userRequest.setRole(Role.ROLE_ADMIN);
		return userService.createUser(userRequest);
	}
}
