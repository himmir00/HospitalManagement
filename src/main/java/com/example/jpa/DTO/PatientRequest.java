package com.example.jpa.DTO;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class PatientRequest {
	private String name;
	private String appointedDepartment;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAppointedDepartment() {
		return appointedDepartment;
	}
	public void setAppointedDepartment(String appointedDepartment) {
		this.appointedDepartment = appointedDepartment;
	}
	
}
