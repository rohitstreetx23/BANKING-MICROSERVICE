package com.hdfc.bank.account_service.repository;

import com.hdfc.bank.account_service.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface AccountRepository
        extends JpaRepository<Account, Long> {

    List<Account> findByCustomerId(String customerId);
}
