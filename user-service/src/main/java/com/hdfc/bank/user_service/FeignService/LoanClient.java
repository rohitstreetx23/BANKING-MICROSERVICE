//package com.hdfc.bank.user_service.FeignService;
//
//import com.HDFC.LoanService.Entity.Loan;
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@FeignClient(name ="LOANSERVICE") // Eureka par registered name
//public interface LoanClient {
//
//    // CREATE Loan
//    @PostMapping("/loans")
//    Loan createLoan(@RequestBody Loan loan);
//
//    // GET All Loans
//    @GetMapping("/loans")
//    List<Loan> getAllLoans();
//
//    // GET Loan By Id
//    @GetMapping("/loans/{id}")
//    Loan getLoanById(@PathVariable Long id);
//
//    // GET Loans By Customer Id
//    @GetMapping("/loans/customer/{customerId}")
//    List<Loan> getLoansByCustomerId(@PathVariable String customerId);
//
//    // UPDATE Loan
//    @PutMapping("/loans/{id}")
//    Loan updateLoan(@PathVariable Long id, @RequestBody Loan loan);
//
//    // DELETE Loan
//    @DeleteMapping("/loans/{id}")
//    void deleteLoan(@PathVariable Long id);
//}
