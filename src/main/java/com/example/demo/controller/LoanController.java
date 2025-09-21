package com.example.demo.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.LoanRequestDto;
import com.example.demo.dto.ResponseDto;

@RestController
@RequestMapping("loan")
@CrossOrigin(origins = "http://localhost:4201")
public class LoanController {

	@PostMapping("/calculate")
	public static ResponseEntity<ResponseDto> calculate(@RequestBody LoanRequestDto request) {

		double principal = request.getPrincipal();
		double annualRate = request.getAnnualRate();
		int years = request.getYears();
		boolean allowExtraEmi = request.isAllowExtraEmi();
		int extraEmiPerYear = request.getExtraEmiPerYear();
		boolean allowStepUp = request.isAllowStepUp();
		double annualIncrementPercent = request.getAnnualIncrementPercent();

		int months = years * 12;
		double r = annualRate / 12 / 100;

		double emi = (principal * r * Math.pow(1 + r, months)) / (Math.pow(1 + r, months) - 1);
		System.out.println("Emi: " + emi);
		double outstanding = principal;
		double totalInterest = 0;
		double totalPrincipal = 0;
		double yearlyInterest = 0;
		double yearlyPrincipal = 0;

		int month = 1;

		List<Map<String, Object>> monthlyList = new ArrayList<>();

		while (outstanding > 0) {
			double interest = outstanding * r;
			double principalComponent = emi - interest;

			if (principalComponent > outstanding) {
				principalComponent = outstanding;
				emi = interest + principalComponent;
			}

			outstanding -= principalComponent;
			totalInterest += interest;
			totalPrincipal += principalComponent;

			yearlyInterest += interest;
			yearlyPrincipal += principalComponent;

			if (allowExtraEmi && month % 12 == 0) {
				double prepay = emi * extraEmiPerYear;
				if (prepay > outstanding)
					prepay = outstanding;
				outstanding -= prepay;
				totalPrincipal += prepay;
				yearlyPrincipal += prepay;
			}

			// Step-up EMI feature
			if (allowStepUp && month % 12 == 0) {
				emi = emi * (1 + annualIncrementPercent / 100);
			}

//			Map for monthly EMI calculation
			Map<String, Object> map = new HashMap<>();
			map.put("month", month);
			map.put("emi", emi);
			map.put("interest", interest);
			map.put("principal", principalComponent);
			map.put("remaining", outstanding);

			monthlyList.add(map);

			// Yearly summary
			if (month % 12 == 0 || outstanding <= 0) {
				System.out.println("--------------------------------------------------");
				System.out.printf(
						"Year %d Completed | Total Interest: %.2f | Total Principal: %.2f | Remaining: %.2f\n",
						month / 12, yearlyInterest, yearlyPrincipal, outstanding);
				System.out.println("--------------------------------------------------");

				yearlyInterest = 0;
				yearlyPrincipal = 0;
			}
			
			month++;
			if (month > months * 2)
				break; // safety
		}
		
//		final response list data
		List<Map<String, Object>> data = new ArrayList<>();

//		Map for total loan calculation
		Map<String, Object> total_calculation = new HashMap<>();
		total_calculation.put("total_principal", totalPrincipal);
		total_calculation.put("total_interest", totalInterest);
		total_calculation.put("total_paid", (totalInterest + totalPrincipal));
		total_calculation.put("required_years", (month - 1) / 12);
		
//		Map for creating final response 
		Map<String, Object> finalData = new HashMap<>();
		finalData.put("yearly_calculation", null);
		finalData.put("total_calculation", total_calculation);
		finalData.put("monthly_calculation", monthlyList);
		
		data.add(finalData);
		ResponseDto response = new ResponseDto(HttpStatus.OK.value(), LocalDateTime.now(), "Calculated Successfully",
				data);
		return new ResponseEntity<ResponseDto>(response, HttpStatus.OK);
	}

}
