package com.example.jpa.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.jpa.DTO.DepartmentRequest;
import com.example.jpa.Service.AdminService;

@RestController
public class AdminController {
	private final AdminService adminService;
	public AdminController(AdminService adminService) {
		this.adminService = adminService;
	}
	//all/doctors", "/department", "/all/departments
	@PostMapping("/department")
	public ResponseEntity<?> createDeaprtment(@RequestBody DepartmentRequest departmentRequest){
		return adminService.createDepartment(departmentRequest);
	}
	
	
	@GetMapping("/all/doctors")
	public ResponseEntity<?> getAllDoctor(){
		return adminService.getAllDoctor();
	}
	
	@GetMapping("/all/departments")
	public ResponseEntity<?> getAllDepartment(){
		return adminService.getAllDepartment();
	}
	
	@GetMapping("/all/appointment")
	public ResponseEntity<?> getAllAppointment(){
		return adminService.getAllAppointment();
	}
	
	@GetMapping("/all/patient")
	public ResponseEntity<?> getAllPatient(){
		return adminService.getAllPatient();
	}
}
