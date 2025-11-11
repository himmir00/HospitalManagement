package com.example.jpa.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.jpa.DTO.DoctorResponse;
import com.example.jpa.DTO.PatientRequest;
import com.example.jpa.Entity.Appointment;
import com.example.jpa.Entity.Department;
import com.example.jpa.Entity.Doctor;
import com.example.jpa.Entity.Patient;
import com.example.jpa.Entity.User;
import com.example.jpa.Enum.Role;
import com.example.jpa.Repository.AppointmentRepository;
import com.example.jpa.Repository.DepartmentRepository;
import com.example.jpa.Repository.DoctorRepository;
import com.example.jpa.Repository.PatientRepository;
@Service
public class PatientService {
	private final PatientRepository patientRepository;
	private final DepartmentRepository departmentRepository;
	private final AppointmentRepository appointmentRepository;
	public PatientService(PatientRepository patientRepository, AppointmentRepository appointmentRepository, DepartmentRepository departmentRepository) {
		this.patientRepository = patientRepository;
		this.departmentRepository = departmentRepository;
		this.appointmentRepository = appointmentRepository;
	}
	public ResponseEntity<?> createPatient(PatientRequest patientRequest, User user) {
		// TODO Auto-generated method stub
		if(user.getRole()!=Role.ROLE_PATIENT) {
			return ResponseEntity
					.status(HttpStatus.FORBIDDEN)
					.body("Only users with PATIENT role can create patient profiles");
		}
		
		if(user.getPatient()!=null) {
			return ResponseEntity
					.status(HttpStatus.FORBIDDEN)
					.body("Doctor with this username already exist.");
		}
		Patient patient = new Patient();
		patient.setName(patientRequest.getName());
		patient.setAppointedDepartment(patientRequest.getAppointedDepartment());
		patient.setUser(user);
		patientRepository.save(patient);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body("New patient created !");
		
	}
	public ResponseEntity<?> seePatientProfile(User user) {
		// TODO Auto-generated method stub
		if (user.getRole() != Role.ROLE_PATIENT) {
            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body("Only patient can access patient profiles");
        }
		
		Patient patient = user.getPatient();
		if (patient == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Patient profile not found. Please create your profile first.");
        }
		
		
        return ResponseEntity.ok(patient);
        
	}
	public ResponseEntity<?> bookAppointment(long patientId, User user) {
		// TODO Auto-generated method stub
		Optional<Patient> patientOpt = patientRepository.findById(patientId);
		if(patientOpt.isEmpty()) {
			return ResponseEntity
					.status(HttpStatus.NOT_FOUND)
					.body("Invalid id");
		}
		
		Patient patient = patientOpt.get();
		boolean isOwner = patient.getUser().getId() == user.getId();
		
		if(!isOwner) {
			return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body("You are not authorized to book appointment for requested patient");
		}
		
		String appointedDepartment = patient.getAppointedDepartment();
		Optional<Department> departmentOpt = departmentRepository.findByName(appointedDepartment);
		Department department = departmentOpt.get();
		List<Doctor> doctors = department.getDoctors();
		
		
		LocalDateTime currentTime = LocalDateTime.now();
		
		Doctor availDoctor = doctors.stream()
	    	.sorted(Comparator.comparing(Doctor::getNextAvailAt, Comparator.nullsLast(Comparator.naturalOrder())))
			.filter(d -> d.getNextAvailAt().isBefore(currentTime) || d.getNextAvailAt().isEqual(currentTime))
			.findFirst()
			.orElseGet(() -> doctors.stream()
			        .filter(d -> d.getNextAvailAt() != null)
			        .min(Comparator.comparing(Doctor::getNextAvailAt))
			        .orElse(doctors.get(0)) 
			);
		
		LocalDateTime appointmentTime = availDoctor.getNextAvailAt().isBefore(currentTime)
				? currentTime
				: availDoctor.getNextAvailAt();
		Appointment appointment = new Appointment();
		appointment.setDoctor(availDoctor);
		appointment.setDoctorName(availDoctor.getName());
		appointment.setPatient(patient);
		appointment.setPatientName(patient.getName());
		appointment.setAppointmentAt(appointmentTime);
		availDoctor.setNextAvailAt(appointmentTime.plusHours(1));
		appointmentRepository.save(appointment);
		return ResponseEntity.ok(appointment);
	}
	public ResponseEntity<?> seePatientAppointment(long patientId, User user) {
		// TODO Auto-generated method stub
		Optional<Patient> patientOpt = patientRepository.findById(patientId);
        if (patientOpt.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Patient not found with ID: " + patientId);
        }
        
        Patient patient = patientOpt.get();
        
        boolean isOwner = user.getId() == patient.getUser().getId();
        boolean isAdmin = user.getRole() == Role.ROLE_ADMIN;
        
        if (!isOwner && !isAdmin) {
            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body("You are not authorized to view this patient's appointment");
        }
        Appointment appointment = patient.getAppointment();
        if(appointment == null) {
        	return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No Appointment Found!");
        }
        return ResponseEntity.ok(appointment);
	}
}

