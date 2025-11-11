package com.example.jpa.Service;

import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.example.jpa.Configuration.CustomUserDetails;
import com.example.jpa.Entity.Patient;
import com.example.jpa.Entity.User;
import com.example.jpa.Repository.PatientRepository;

@Service("patientSecurityService")
public class PatientSecurity {
	private final PatientRepository patientRepository;
	
	public PatientSecurity(PatientRepository patientRepository) {
		this.patientRepository = patientRepository;
	}
	
	public boolean isOwner(long patientId, Authentication authentication) {
		if(authentication == null || !authentication.isAuthenticated()) {
			return false;
		}
		
		CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
		User user = customUserDetails.getUser();
		
		Optional<Patient> patientOpt = patientRepository.findById(patientId);
		if(patientOpt.isEmpty()) {
			return false;
		}
		
		Patient patient = patientOpt.get();
		
		return patient.getUser().getId() == user.getId();
	}
}
