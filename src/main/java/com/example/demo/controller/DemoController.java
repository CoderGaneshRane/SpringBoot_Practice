package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.DemoService;
import com.example.demo.utility.DemoUtility;

@RestController
@RequestMapping("/products")
public class DemoController {

	private final DemoService service;

	public DemoController(DemoService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<DemoUtility> addProduct(@RequestBody DemoUtility product) {
		DemoUtility savedProduct = service.addNewProduct(product);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
	}

	@GetMapping
	public ResponseEntity<List<DemoUtility>> getAllProducts() {
		return ResponseEntity.ok(service.getAllProducts());
	}

	@GetMapping("/{id}")
	public ResponseEntity<DemoUtility> getProductById(@PathVariable Integer id) {
		return ResponseEntity.ok(service.getProductById(id));
	}

	@GetMapping("/search")
	public ResponseEntity<DemoUtility> getProductByName(@RequestParam String name) {
		return ResponseEntity.ok(service.getProductByName(name));
	}

	// --------------------------- Without DB -----------------------------------

//	@GetMapping("/email-validation")
//	public ResponseEntity<Map<String, Object>> validateEmail(@RequestParam String email) {
//		boolean isEmail = email.contains("@gmail.com");
//		Map<String, Object> response = new HashMap<>();
//		if (!isEmail) {
//			throw new CustomException("Email is Invalid Please enter valid email");
//		}
//		response.put("timestamp", LocalDateTime.now());
//		response.put("Status", 200);
//		response.put("Message", "Email is Valid");
//		return ResponseEntity.status(HttpStatus.OK).body(response);
//	}
}
