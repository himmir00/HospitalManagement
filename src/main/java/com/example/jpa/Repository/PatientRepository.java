package com.example.jpa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.jpa.Entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long>{

}
