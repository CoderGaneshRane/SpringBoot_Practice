package com.example.demo.dto;

public class LoanRequestDto {
	private double principal;
	private double annualRate;
	private int years;
	private boolean allowExtraEmi;
	private int extraEmiPerYear;
	private boolean allowStepUp;
	private double annualIncrementPercent;
	
	public LoanRequestDto() {
		// TODO Auto-generated constructor stub
	}

	public LoanRequestDto(double principal, double annualRate, int years, boolean allowExtraEmi, int extraEmiPerYear,
			boolean allowStepUp, double annualIncrementPercent) {
		super();
		this.principal = principal;
		this.annualRate = annualRate;
		this.years = years;
		this.allowExtraEmi = allowExtraEmi;
		this.extraEmiPerYear = extraEmiPerYear;
		this.allowStepUp = allowStepUp;
		this.annualIncrementPercent = annualIncrementPercent;
	}

	public double getPrincipal() {
		return principal;
	}

	public void setPrincipal(double principal) {
		this.principal = principal;
	}

	public double getAnnualRate() {
		return annualRate;
	}

	public void setAnnualRate(double annualRate) {
		this.annualRate = annualRate;
	}

	public int getYears() {
		return years;
	}

	public void setYears(int years) {
		this.years = years;
	}

	public boolean isAllowExtraEmi() {
		return allowExtraEmi;
	}

	public void setAllowExtraEmi(boolean allowExtraEmi) {
		this.allowExtraEmi = allowExtraEmi;
	}

	public int getExtraEmiPerYear() {
		return extraEmiPerYear;
	}

	public void setExtraEmiPerYear(int extraEmiPerYear) {
		this.extraEmiPerYear = extraEmiPerYear;
	}

	public boolean isAllowStepUp() {
		return allowStepUp;
	}

	public void setAllowStepUp(boolean allowStepUp) {
		this.allowStepUp = allowStepUp;
	}

	public double getAnnualIncrementPercent() {
		return annualIncrementPercent;
	}

	public void setAnnualIncrementPercent(double annualIncrementPercent) {
		this.annualIncrementPercent = annualIncrementPercent;
	}

	@Override
	public String toString() {
		return "LoanRequestDto [principal=" + principal + ", annualRate=" + annualRate + ", years=" + years
				+ ", allowExtraEmi=" + allowExtraEmi + ", extraEmiPerYear=" + extraEmiPerYear + ", allowStepUp="
				+ allowStepUp + ", annualIncrementPercent=" + annualIncrementPercent + "]";
	}
	
	
}
