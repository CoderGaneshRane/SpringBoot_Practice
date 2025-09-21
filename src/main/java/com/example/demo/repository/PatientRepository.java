package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.utility.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long>{
	public List<Patient> getAllByCity(String city);
}
