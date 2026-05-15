package com.hdfc.bank.transaction.Service.impl;

import com.hdfc.bank.transaction.Entity.Transaction;
import com.hdfc.bank.transaction.Repositroy.TransacationRepository;
import com.hdfc.bank.transaction.Service.TransacationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class TransacationServiceImpl implements TransacationService {

    @Autowired
    private TransacationRepository transactionRepository;

    // CREATE
    @Override
    public Transaction create(Transaction transaction) {
        transaction.setTransactionId(UUID.randomUUID().toString());
        transaction.setStatus("SUCCESS");
        transaction.setCreatedAt(LocalDateTime.now());
        transactionRepository.save(transaction);
        return transaction;
    }

    @Override
    public List<Transaction> getByCustomerId(String customerId) {
        return transactionRepository.findByCustomerId(customerId);
    }

    // GET ALL
    @Override
    public List<Transaction> getAll() {
        return transactionRepository.findAll();
    }

    // GET BY ID
    @Override
    public Transaction getSingleId(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }

    // UPDATE
    @Override
    public Transaction updateTransaction(Long id, Transaction transcation) {

        Transaction existing = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        existing.setAmount(transcation.getAmount());
        existing.setTransactionType(transcation.getTransactionType());
        existing.setStatus(transcation.getStatus());

        return transactionRepository.save(existing);
    }

    // DELETE
    @Override
    public void deletetransactionById(Long id) {

        Transaction transcation = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        transactionRepository.delete(transcation);
    }

}