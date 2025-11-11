package com.example.jpa.Entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private LocalDateTime appointmentAt;
	
	@OneToOne
	@JoinColumn(name = "patient_id", unique= true, nullable= false)
	@JsonBackReference(value = "patient-appointment")
	private Patient patient;
	
	@ManyToOne
	@JoinColumn(name = "doctor_id", nullable= false)
	@JsonBackReference(value = "doctor-appointment")
	private Doctor doctor;
	
	private String patientName;
	private String doctorName;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public LocalDateTime getAppointmentAt() {
		return appointmentAt;
	}
	public void setAppointmentAt(LocalDateTime appointmentAt) {
		this.appointmentAt = appointmentAt;
	}
	public Patient getPatient() {
		return patient;
	}
	public void setPatient(Patient patient) {
		this.patient = patient;
	}
	public Doctor getDoctor() {
		return doctor;
	}
	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
}
