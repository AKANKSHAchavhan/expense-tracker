package com.example.expense_tracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.expense_tracker.dto.TransactionDTO;
import com.example.expense_tracker.entity.Transaction;
import com.example.expense_tracker.repository.TransactionRepository;

@Service
public class TransactionService {
	@Autowired
	private TransactionRepository transactionRepository;
	
	public Transaction saveTransaction(TransactionDTO transactionDTO) {
		
		Transaction transaction = new Transaction();
		transaction.setAmount(transactionDTO.getAmount());
		transaction.setType(transactionDTO.getType());
		transaction.setCategory(transactionDTO.getCategory());
		transaction.setDate(transactionDTO.getDate());
		transaction.setDescription(transactionDTO.getDescription());
		
		return transactionRepository.save(transaction);
	}
	
	public List<Transaction> getAllTransactions() {
		return transactionRepository.findAll();
	}
	
	public Transaction getTransactionById(Long id) {
	    return transactionRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Transaction not found"));
	}
	
	public List<Transaction> getTransactionsByCategory(String category){
		return transactionRepository.findByCategory(category);
	}
	
	public List<Transaction> getTransactionByType(String type){
		return transactionRepository.findByType(type);
	}
	
	public Double getTotalIncome() {
		
		List<Transaction> incomes = transactionRepository.findByType("Income");
		
		return incomes.stream().mapToDouble(Transaction::getAmount).sum();
	}
	
	public Double getBalance() {
		return getTotalIncome() - getTotalExpense();
 	}
	
	public Double getTotalExpense() {
		List<Transaction> expenses = transactionRepository.findByType("Expense");
		
		return expenses.stream().mapToDouble(Transaction::getAmount).sum();
	}
	public void deleteTransaction(Long id) {
		transactionRepository.deleteById(id);
	}
	
	public Transaction updateTransaction(Long id, TransactionDTO updateTransactionDTO) {
		
		Transaction transaction = transactionRepository.findById(id).orElse(null);
		
		if (transaction !=null) {
			transaction.setAmount(updateTransactionDTO.getAmount());
			transaction.setType(updateTransactionDTO.getType());
			transaction.setCategory(updateTransactionDTO.getCategory());
			transaction.setDate(updateTransactionDTO.getDate());
			transaction.setDescription(updateTransactionDTO.getDescription());
			
			return transactionRepository.save(transaction);
		}
		throw new RuntimeException("Transaction not found");
	}
}
