package com.hdfc.bank.account_service.service;

import com.hdfc.bank.account_service.Entity.Account;

import java.util.List;

public interface AccountService {

    Account create(Account account);

    List<Account> getAll();

    List<Account> getAccountsByCustomerId(String customerId);

    Account updateAccountById(Long id, Account account);

    void deleteAccountById(Long id);
}
