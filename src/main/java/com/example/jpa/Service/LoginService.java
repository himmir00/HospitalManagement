package com.example.jpa.Service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.jpa.Configuration.CustomUserDetails;
import com.example.jpa.Configuration.JwtUtil;
import com.example.jpa.DTO.LoginRequest;
import com.example.jpa.DTO.LoginResponse;
@Service
public class LoginService {
	private final JwtUtil jwtUtil;
	private final CustomUserDetailsService customUserDetailsService;
	private final AuthenticationManager authenticationManager;
	public LoginService(JwtUtil jwtUtil, AuthenticationManager authenticationManager, CustomUserDetailsService customUserDetailsService) {
		this.authenticationManager = authenticationManager;
		this.customUserDetailsService = customUserDetailsService;
		this.jwtUtil = jwtUtil;

	}
	public ResponseEntity<?> login(LoginRequest loginRequest) {
		// TODO Auto-generated method stub
		try {
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(
							loginRequest.getUsername(),
							loginRequest.getPassword()));
			
			UserDetails userDetails = customUserDetailsService.loadUserByUsername(loginRequest.getUsername());
			CustomUserDetails customUserDetails = (CustomUserDetails) userDetails;
			
			String jwt = jwtUtil.generateToken(userDetails.getUsername(), customUserDetails.getUser().getRole().name());
			LoginResponse loginResponse = new LoginResponse();
			loginResponse.setToken(jwt);
			loginResponse.setUsername(userDetails.getUsername());
			loginResponse.setRole(customUserDetails.getUser().getRole().name());
			loginResponse.setMessage("Login Successful !");
			return ResponseEntity.ok(loginResponse);
			
		}
		catch(BadCredentialsException e) {
			return ResponseEntity
					.status(HttpStatus.UNAUTHORIZED)
					.body("Invalid username or password ! ");
		}
		catch(Exception e) {
			return ResponseEntity
					.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("An error occurred during login: " + e.getMessage());
		}
		
	}

}
