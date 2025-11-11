package com.example.jpa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.jpa.Entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long>{

}
