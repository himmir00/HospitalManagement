package com.example.jpa.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.jpa.Configuration.CustomUserDetails;
import com.example.jpa.DTO.DoctorRequest;
import com.example.jpa.Service.DoctorService;

@RestController
public class DoctorController {
	// "/doctor/profile", "/doctor/appointment
	private final DoctorService doctorService;
	public DoctorController(DoctorService doctorService) {
		this.doctorService = doctorService;
	}
	
	@PostMapping("/doctor")
	public ResponseEntity<?> createDoctor(@RequestBody DoctorRequest doctorRequest,@AuthenticationPrincipal CustomUserDetails customUserDetails){
		return doctorService.createDoctor(doctorRequest, customUserDetails.getUser());
	}
	
	@GetMapping("/doctor/profile")
	@PreAuthorize("hasRole('DOCTOR')")
	public ResponseEntity<?> seeDoctorProfile(@AuthenticationPrincipal CustomUserDetails customUserDetails){
		return doctorService.seeDoctorProfile(customUserDetails.getUser());
	}
	
	@GetMapping("/doctor/appointment")
	@PreAuthorize("hasRole('DOCTOR')")
	public ResponseEntity<?> seeAppointment(@AuthenticationPrincipal CustomUserDetails customUserDetails){
		return doctorService.seeAppointment(customUserDetails.getUser());
	}
	
}
