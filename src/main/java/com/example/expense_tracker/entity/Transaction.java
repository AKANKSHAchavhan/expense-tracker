package com.example.expense_tracker.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Transaction {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Positive(message = "Amount must be positive")
	private double amount;
	@NotBlank(message = "Type is required")
	private String type;
	private LocalDate date;
	@NotBlank(message = "Category is required")
	private String category;
	@NotBlank(message = "Description is required")
	private String description;
	
	public Transaction() {
		
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public double getAmount() {
		return amount;
	}
	public Transaction(Long id, double amount, String type, String category, LocalDate date, String description) {
		super();
		this.id=id;
		this.amount=amount;
		this.type=type;
		this.category=category;
		this.date=date;
		this.description=description;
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
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
}
