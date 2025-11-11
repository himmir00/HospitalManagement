package com.example.jpa.DTO;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class DoctorRequest {
	private String name;
	private LocalDate dateOfJoining;
	private LocalDateTime nextAvailAt;
	private long departmentId;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDate getDateOfJoining() {
		return dateOfJoining;
	}
	public void setDateOfJoining(LocalDate dateOfJoining) {
		this.dateOfJoining = dateOfJoining;
	}
	public LocalDateTime getNextAvailAt() {
		return nextAvailAt;
	}
	public void setNextAvailAt(LocalDateTime nextAvailAt) {
		this.nextAvailAt = nextAvailAt;
	}
	public long getDepartmentId() {
		return departmentId;
	}
	public void setDepartmentId(long departmentId) {
		this.departmentId = departmentId;
	}
	
}
