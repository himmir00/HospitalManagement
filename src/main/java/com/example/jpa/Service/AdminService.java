package com.example.jpa.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.jpa.DTO.DepartmentRequest;
import com.example.jpa.Entity.Appointment;
import com.example.jpa.Entity.Department;
import com.example.jpa.Entity.Doctor;
import com.example.jpa.Entity.Patient;
import com.example.jpa.Repository.AppointmentRepository;
import com.example.jpa.Repository.DepartmentRepository;
import com.example.jpa.Repository.DoctorRepository;
import com.example.jpa.Repository.PatientRepository;
@Service
public class AdminService {
	private final DepartmentRepository departmentRepository;
	private final DoctorRepository doctorRepository;
	private final AppointmentRepository appointmentRepository;
	private final PatientRepository patientRepository;
	
	public AdminService(DepartmentRepository departmentRepository, DoctorRepository doctorRepository, AppointmentRepository appointmentRepository, PatientRepository patientRepository) {
		this.departmentRepository = departmentRepository;
		this.doctorRepository = doctorRepository;
		this.appointmentRepository = appointmentRepository;
		this.patientRepository = patientRepository;
	}
	
	public ResponseEntity<?> getAllDepartment(){
		List<Department> departments = departmentRepository.findAll();
		if (departments.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No doctors found");
        }
        return ResponseEntity.ok(departments);
	}

	public ResponseEntity<?> createDepartment(DepartmentRequest departmentRequest) {
		// TODO Auto-generated method stub
		Optional<Department> existingDepartment = departmentRepository.findByName(departmentRequest.getName());
		if(existingDepartment.isPresent()) {
			return ResponseEntity
					.status(HttpStatus.CONFLICT)
					.body("Department name already exist");
		}
		
		Department department = new Department();
		department.setName(departmentRequest.getName());
		departmentRepository.save(department);
		
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body("Department " + departmentRequest.getName() + " is created !");
	}

	public ResponseEntity<?> getAllDoctor() {
		// TODO Auto-generated method stub
		List<Doctor> doctors = doctorRepository.findAll();
		if (doctors.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No doctors found");
        }
        return ResponseEntity.ok(doctors);
	}

	public ResponseEntity<?> getAllAppointment() {
		// TODO Auto-generated method stub
		List<Appointment> appointments = appointmentRepository.findAll();
		if (appointments.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No appointments found");
        }
        return ResponseEntity.ok(appointments);
	}

	public ResponseEntity<?> getAllPatient() {
		// TODO Auto-generated method stub
		List<Patient> patients = patientRepository.findAll();
		if (patients.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No patients found");
        }
        return ResponseEntity.ok(patients);
	}

}
