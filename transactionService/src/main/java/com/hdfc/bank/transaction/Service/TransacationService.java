package com.hdfc.bank.transaction.Service;

import com.hdfc.bank.transaction.Entity.Transaction;

import java.util.List;

public interface TransacationService {

    // CREATE transaction
    Transaction create(Transaction transcation);

    // GET all transactions
    List<Transaction> getAll();

    // GET transaction by ID
    Transaction getSingleId(Long id);

    // UPDATE transaction by ID
    Transaction updateTransaction(Long id, Transaction transcation);

    // DELETE transaction
    void deletetransactionById(Long id);

    List<Transaction> getByCustomerId(String customerId);
}
