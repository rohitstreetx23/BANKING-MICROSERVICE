package com.HDFC.LoanService.Service.impl;

import com.HDFC.LoanService.Entity.Loan;
import com.HDFC.LoanService.Repositry.LoanRepository;
import com.HDFC.LoanService.Service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanServiceImpl implements LoanService {

    @Autowired
    private LoanRepository loanRepository;


    @Override
    public Loan createLoan(Loan loan) {
        return loanRepository.save(loan);
    }

    @Override
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    @Override
    public Loan getLoanById(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
    }

    @Override
    public List<Loan> getByCustomerId(String customerId) {
        return loanRepository.findByCustomerId(customerId);
    }

    @Override
    public Loan updateLoanById(Long id, Loan loan) {
        Loan existing = getLoanById(id);
        return loanRepository.save(existing);
    }

    @Override
    public void deleteLoanById(Long id) {
        loanRepository.deleteById(id);
    }

    @Override
    public List<Loan> getLoansByCustomerId(String customerId) {
        return loanRepository.findByCustomerId(customerId);
    }
}

