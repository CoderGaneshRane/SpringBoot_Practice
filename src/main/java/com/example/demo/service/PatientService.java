package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ResponseDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.PatientRepository;
import com.example.demo.utility.Patient;

@Service
public class PatientService {
	
	@Autowired
	private PatientRepository patientRepository;
	
	public Patient addNewPatient(Patient patient) {
		return patientRepository.save(patient);
	}
	
	public ResponseEntity<ResponseDto> getPatientbyId(Long id) {
		Optional<Patient> patient = patientRepository.findById(id);
		System.out.println("\n"+patient);
		if(patient.isEmpty()) {
			throw new ResourceNotFoundException("Patient not found for id "+id);
		}
		ResponseDto response = new ResponseDto(HttpStatus.OK.value(), LocalDateTime.now(), "Patient found successfully", patient);
		return new ResponseEntity<ResponseDto>(response, HttpStatus.OK);
	}
	
	public List<Patient> getAllPatients(){
		return patientRepository.findAll();
	}
	
	public void deletePatients() {
		patientRepository.deleteAll();
	}
	
	public ResponseEntity<ResponseDto> addPatients(List<Patient> patients){
		List<Patient> patientList =  patientRepository.saveAll(patients);
		ResponseDto response = new ResponseDto(HttpStatus.OK.value(), LocalDateTime.now(), "Patients Added Successfully", patientList);
		return new ResponseEntity<ResponseDto>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseDto> getPatientbyCity(String city){
		List<Patient> patientList = patientRepository.getAllByCity(city);
		ResponseDto response = new ResponseDto(HttpStatus.OK.value(), LocalDateTime.now(), "Patients By Name Retrived Successfully", patientList);
		return new ResponseEntity<ResponseDto>(response, HttpStatus.OK);
	}
}
