package com.hdfc.bank.transaction.Repositroy;

import com.hdfc.bank.transaction.Entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransacationRepository extends JpaRepository<Transaction,Long> {

    List<Transaction> findByCustomerId(String customerId);

}