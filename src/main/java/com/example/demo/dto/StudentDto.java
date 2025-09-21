package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StudentDto {
	
	@NotBlank(message = "Please enter student name")
	@Size(min = 2)
	private String name;
	
	@NotBlank(message = "Please enter id")
	@Size(min = 2)
	private long id;
	
	public StudentDto() {
		// TODO Auto-generated constructor stub
	}

	public StudentDto(@NotBlank(message = "Please enter student name") @Size(min = 2) String name,
			@NotBlank(message = "Please enter id") @Size(min = 2) long id) {
		super();
		this.name = name;
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}
	
	
}
