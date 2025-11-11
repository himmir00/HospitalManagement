package com.example.jpa.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.jpa.Configuration.CustomUserDetails;
import com.example.jpa.DTO.AppointmentResponse;
import com.example.jpa.DTO.DoctorRequest;
import com.example.jpa.DTO.DoctorResponse;
import com.example.jpa.Entity.Appointment;
import com.example.jpa.Entity.Department;
import com.example.jpa.Entity.Doctor;
import com.example.jpa.Entity.User;
import com.example.jpa.Enum.Role;
import com.example.jpa.Repository.DepartmentRepository;
import com.example.jpa.Repository.DoctorRepository;
@Service
public class DoctorService {
	private final DoctorRepository doctorRepository;
	private final DepartmentRepository departmentRepository;
	public DoctorService(DoctorRepository doctorRepository, DepartmentRepository departmentRepository) {
		this.doctorRepository = doctorRepository;
		this.departmentRepository = departmentRepository;
	}
	public ResponseEntity<?> createDoctor(DoctorRequest doctorRequest, User user) {
		// TODO Auto-generated method stub
		if(user.getRole()!=Role.ROLE_DOCTOR) {
			return ResponseEntity
					.status(HttpStatus.FORBIDDEN)
					.body("Only users with DOCTOR role can create doctor profiles");
		}
		
		if(user.getDoctor()!=null) {
			return ResponseEntity
					.status(HttpStatus.CONFLICT)
					.body("Doctor with this username already exist.");
		}
		Optional<Department> department = departmentRepository.findById(doctorRequest.getDepartmentId());
		if(department.isEmpty()) {
			return ResponseEntity
					.status(HttpStatus.NOT_FOUND)
					.body("Department not found!");
		}
		Doctor doctor = new Doctor();
		doctor.setName(doctorRequest.getName());
		doctor.setDepartment(department.get());
		doctor.setDateOfJoining(doctorRequest.getDateOfJoining());
		doctor.setNextAvailAt(doctorRequest.getNextAvailAt());
		doctor.setUser(user);
        doctorRepository.save(doctor);
        return ResponseEntity
        		.status(HttpStatus.CREATED)
        		.body("Doctor created successfully");
		
	}
	public ResponseEntity<?> seeDoctorProfile(User user) {
		// TODO Auto-generated method stub
		if (user.getRole() != Role.ROLE_DOCTOR) {
            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body("Only doctors can access doctor profiles");
        }
		
		Doctor doctor = user.getDoctor();
		if (doctor == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Doctor profile not found. Please create your profile first.");
        }
		
		DoctorResponse response = new DoctorResponse();
        response.setId(doctor.getId());
        response.setName(doctor.getName());
        response.setDateOfJoining(doctor.getDateOfJoining());
        response.setNextAvailAt(doctor.getNextAvailAt());
        response.setUsername(doctor.getUser().getUsername());
        response.setDepartmentId(doctor.getDepartment().getId());
        response.setDepartmentName(doctor.getDepartment().getName());
        return ResponseEntity.ok(response);

	}
	
	@Transactional(readOnly = true)
	public ResponseEntity<?> seeAppointment(User user) {
		// TODO Auto-generated method stub
		if (user.getRole() != Role.ROLE_DOCTOR) {
            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body("Only doctors can access doctor profiles");
        }
		
		Doctor doctor = doctorRepository.findById(user.getDoctor().getId())
	            .orElseThrow(() -> new RuntimeException("Doctor not found"));
		
		
		List<Appointment> appointments = doctor.getAppointments();
		if (appointments == null || appointments.isEmpty()) {
	        return ResponseEntity
	                .ok("No appointments found for this doctor.");
	    }
		List<AppointmentResponse> appointmentResponse = appointments.stream()
			    .map(appointment -> new AppointmentResponse(
			        appointment.getId(),
			        appointment.getPatientName(),  
			        appointment.getDoctorName(),
			        appointment.getAppointmentAt()
			    ))
			    .toList();
		return ResponseEntity.ok(appointmentResponse);
	}
}
