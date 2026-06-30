package com.example.expense_tracker.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TransactionDTO {
	@NotNull(message = "Amount cannot be null")
	private Double amount;
	
	@NotBlank(message = "Type cannot be blank")
	private String type;
	
	@NotBlank(message = "Category cannot be blank")
	private String category;
	
	@NotNull(message = "Date cannot be null")
	private LocalDate date;
	
	@NotBlank(message = "Description cannot be blank")
	private String description;
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	
}
