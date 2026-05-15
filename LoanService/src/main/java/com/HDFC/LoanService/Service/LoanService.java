package com.HDFC.LoanService.Service;

import com.HDFC.LoanService.Entity.Loan;


import java.util.List;

public interface LoanService {

    Loan createLoan(Loan loan);

    List<Loan>getAllLoans();


    Loan getLoanById(Long id);

    List<Loan> getByCustomerId(String customerId);

    Loan updateLoanById(Long id, Loan loan);

    void deleteLoanById(Long id);

    List<Loan> getLoansByCustomerId(String customerId);
}
