package com.hdfc.bank.transaction.Controller;

import com.hdfc.bank.transaction.Entity.Transaction;
import com.hdfc.bank.transaction.Service.TransacationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransacationContoller {

    @Autowired
    private TransacationService transacationService;

    // Create Information
    @PostMapping
    public ResponseEntity<Transaction> createTransaction(@RequestBody Transaction transcation) {
        return ResponseEntity.ok(transacationService.create(transcation));
    }

    // Get All transactions
    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransaction() {
        return ResponseEntity.ok(transacationService.getAll());
    }

    // Get Transaction by ID
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable Long id) {
        return ResponseEntity.ok(transacationService.getSingleId(id));
    }

    // Get Transaction By CustomerID
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Transaction>> getByCustomerId(@PathVariable String customerId) {
        return ResponseEntity.ok(transacationService.getByCustomerId(customerId));
    }

    // Update transaction by ID
    @PutMapping("/{id}")
    public ResponseEntity<Transaction> updatetransactionById(@PathVariable Long id, @RequestBody Transaction transaction) {
        return ResponseEntity.ok(transacationService.updateTransaction(id, transaction));
    }

    // DELETE transaction by id
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransactionByid(@PathVariable Long id) {
        transacationService.deletetransactionById(id);
        return ResponseEntity.ok("Transaction delete successfully");
    }
}
