package com.example.jpa.DTO;

import java.time.LocalDateTime;

public class AppointmentResponse {
    private long id;
    private String patientName;
    private String doctorName;
    private LocalDateTime appointmentAt;

    public AppointmentResponse(long id, String patientName, String doctorName, LocalDateTime appointmentAt) {
        this.id = id;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.appointmentAt = appointmentAt;
    }

    public AppointmentResponse() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public LocalDateTime getAppointmentAt() {
        return appointmentAt;
    }

    public void setAppointmentAt(LocalDateTime appointmentAt) {
        this.appointmentAt = appointmentAt;
    }
}
