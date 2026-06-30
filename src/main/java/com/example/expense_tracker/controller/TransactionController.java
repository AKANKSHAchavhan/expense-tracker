package com.example.expense_tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.expense_tracker.dto.TransactionDTO;
import com.example.expense_tracker.entity.Transaction;
import com.example.expense_tracker.service.TransactionService;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import jakarta.validation.Valid;

@RestController
public class TransactionController {
	
	@Autowired
	private TransactionService transactionService;
	
	@PostMapping("/add")
	public ResponseEntity<Transaction>  addTransaction(@Valid @RequestBody TransactionDTO transactionDTO) {
		Transaction savedTransaction =  transactionService.saveTransaction(transactionDTO);
		return new ResponseEntity<>(savedTransaction, HttpStatus.CREATED);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Transaction>> getAllTransactions() {
		List<Transaction> transactions = transactionService.getAllTransactions();
		return new ResponseEntity<>(transactions, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Transaction> getTransactionById(@PathVariable Long id) {
		Transaction transaction = transactionService.getTransactionById(id);
	    return new ResponseEntity<>(transaction, HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String>deleteTransaction(@PathVariable Long id) {
		transactionService.deleteTransaction(id);
		return new ResponseEntity<>("Transaction deleted successfully", HttpStatus.OK);
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<Transaction>updateTransaction(@PathVariable Long id, @Valid @RequestBody TransactionDTO updateTransactionDTO) {
		Transaction updatedTransaction = transactionService.updateTransaction(id, updateTransactionDTO);
		return new ResponseEntity<>(updatedTransaction, HttpStatus.OK);
	}
	
	@GetMapping("/category/{category}")
	public ResponseEntity<List<Transaction>> getByCategory(@PathVariable String category){
		List<Transaction> transactions = transactionService.getTransactionsByCategory(category);
		return new ResponseEntity<>(transactions, HttpStatus.OK);
	}
	
	@GetMapping("/type/{type}")
	public ResponseEntity<List<Transaction>> getByType(@PathVariable String type){
		List<Transaction> transactions = transactionService.getTransactionbyType(type);
		
		return new ResponseEntity<>(transactions, HttpStatus.OK);
	}
	
	@GetMapping("/income/total")
	public ResponseEntity<Double> getTotalIncome(){
		Double totalIncome = transactionService.getTotalIncome();
		return new ResponseEntity<>(totalIncome, HttpStatus.OK);
	}
	
	@GetMapping("/expense/total")
	public ResponseEntity<Double> getTotalExpense(){
		Double totalExpense = transactionService.getTotalExpense();
		
		return new ResponseEntity<>(totalExpense, HttpStatus.OK);
	}
	
	@GetMapping("/balance")
	public ResponseEntity<Double> getBalance(){
		Double balance = transactionService.getBalance();
		return new ResponseEntity<>(balance, HttpStatus.OK);
	}
}