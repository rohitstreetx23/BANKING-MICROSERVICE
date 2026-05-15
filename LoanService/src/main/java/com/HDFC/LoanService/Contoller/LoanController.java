package com.HDFC.LoanService.Contoller;


import com.HDFC.LoanService.Entity.Loan;
import com.HDFC.LoanService.Service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
public class LoanController {


    @Autowired
    private LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    // ✅ CREATE LOAN
    @PostMapping
    public ResponseEntity<Loan> createLoan(@RequestBody Loan loan) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(loanService.createLoan(loan));
    }

    // ✅ GET ALL LOANS
    @GetMapping
    public ResponseEntity<List<Loan>> getAllLoans() {
        return ResponseEntity.ok(loanService.getAllLoans());
    }

    // ✅ GET LOAN BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Loan> getLoanById(@PathVariable Long id) {
        return ResponseEntity.ok(loanService.getLoanById(id));
    }

    // ✅ GET LOANS BY CUSTOMER ID
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Loan>> getLoansByCustomerId(@PathVariable String customerId) {
        return ResponseEntity.ok(loanService.getLoansByCustomerId(customerId));
    }

    // ✅ UPDATE LOAN BY ID
    @PutMapping("/{id}")
    public ResponseEntity<Loan> updateLoan(
            @PathVariable Long id,
            @RequestBody Loan loan
    ) {
        return ResponseEntity.ok(loanService.updateLoanById(id, loan));
    }

    // ✅ DELETE LOAN BY ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLoan(@PathVariable Long id) {
        loanService.deleteLoanById(id);
        return ResponseEntity.ok("Loan deleted successfully");
    }


//    @Value("${server.port}")
//    private String port2;
//    @GetMapping("/hello")
//    public String hello(){
//        return "Loan Service register this no of port"+port2;
//    }
}
