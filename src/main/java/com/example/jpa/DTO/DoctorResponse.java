package com.example.jpa.DTO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.example.jpa.Entity.Appointment;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class DoctorResponse {
    private long id;
    private String name;
    private LocalDate dateOfJoining;
    private LocalDateTime nextAvailAt;
    private String username;
    private long departmentId;
    private String departmentName;
    private List<Appointment> appointment;
    
    public long getId() {
        return id;
    }
    
    public void setId(long id) {
        this.id = id;
    }
    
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
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public long getDepartmentId() {
        return departmentId;
    }
    
    public void setDepartmentId(long departmentId) {
        this.departmentId = departmentId;
    }
    
    public String getDepartmentName() {
        return departmentName;
    }
    
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    
    }
  
}
