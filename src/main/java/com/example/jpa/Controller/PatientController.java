package com.example.jpa.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.jpa.Configuration.CustomUserDetails;
import com.example.jpa.DTO.PatientRequest;
import com.example.jpa.Service.PatientService;

@RestController
public class PatientController {
	private final PatientService patientService;
	public PatientController(PatientService patientService) {
		this.patientService = patientService;
	}
	
	@PostMapping("/patient")
	public ResponseEntity<?> createPatient(@RequestBody PatientRequest patientRequest, @AuthenticationPrincipal CustomUserDetails customUserDetails){
		return patientService.createPatient(patientRequest, customUserDetails.getUser());
	}
	
	@GetMapping("/patient/profile")
	@PreAuthorize("hasRole('PATIENT)")
	public ResponseEntity<?> seePatientProfile( @AuthenticationPrincipal CustomUserDetails customUserDetails){
		return patientService.seePatientProfile( customUserDetails.getUser());
	}
	
	@GetMapping("/book/appointment/{patientId}")
	@PreAuthorize("hasRole('PATIENT) and patientSecuirtyService.isOwner(#patientId, authentication)")
	public ResponseEntity<?> bookAppointment(@PathVariable long patientId, @AuthenticationPrincipal CustomUserDetails customUserDetails){
		return patientService.bookAppointment(patientId, customUserDetails.getUser());
	}
	
	@GetMapping("/see/appointment/{patientId}")
	@PreAuthorize("hasRole('ADMIN') or hasRole('PATIENT) and patientSecurityService.isOwner(#patientId, authentication)")
	public ResponseEntity<?> seePatientAppointment(@PathVariable long patientId, @AuthenticationPrincipal CustomUserDetails customUserDetails){
		return patientService.seePatientAppointment(patientId, customUserDetails.getUser());
	}
}
