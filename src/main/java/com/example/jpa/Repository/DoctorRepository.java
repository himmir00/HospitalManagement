package com.example.jpa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.jpa.Entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long>{

}
