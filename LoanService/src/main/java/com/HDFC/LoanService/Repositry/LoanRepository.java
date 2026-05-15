package com.HDFC.LoanService.Repositry;

import com.HDFC.LoanService.Entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan>findByCustomerId(String customerId);
}
