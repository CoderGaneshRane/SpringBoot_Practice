package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ResponseDto;
import com.example.demo.service.PatientService;
import com.example.demo.utility.Patient;

@RestController
@RequestMapping("/patients")
public class PatientController {
	
	@Autowired
	private PatientService patientService;
	
	@PostMapping("/add-new-patient")
	public Patient addNewPatient(@RequestBody Patient patient) {
		return patientService.addNewPatient(patient);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<ResponseDto> getPatientById(@PathVariable Long id) {
		return patientService.getPatientbyId(id);
	}
	
	@GetMapping
	public List<Patient> getAllPatients(){
		return patientService.getAllPatients();
	}
	
	@DeleteMapping("/delete-patients")
	public void deletePatients() {
	   patientService.deletePatients();
	}
	
	@PostMapping("/add-patients")
	public ResponseEntity<ResponseDto> addPatients(@RequestBody List<Patient> patients) {
		return patientService.addPatients(patients);
	}
	
	@GetMapping("/get-by-city")
	public ResponseEntity<ResponseDto> getPatientsByCity(@RequestParam String city){
		return patientService.getPatientbyCity(city);
	}
}
