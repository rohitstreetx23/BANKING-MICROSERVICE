package com.hdfc.bank.account_service.controller;

import com.hdfc.bank.account_service.Entity.Account;
import com.hdfc.bank.account_service.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    // CREATE ACCOUNT
    @PostMapping
    public ResponseEntity<Account> createAccount(
            @RequestBody Account account) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(accountService.create(account));
    }

    // GET ALL ACCOUNTS
    @GetMapping
    public ResponseEntity<List<Account>> getAllAccount() {
        return ResponseEntity.ok(accountService.getAll());
    }

    // ✅ FIXED ENDPOINT (IMPORTANT)
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Account>> getAccountsByCustomerId(
            @PathVariable String customerId) {
        return ResponseEntity.ok(
                accountService.getAccountsByCustomerId(customerId)
        );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Account> updateById(
            @PathVariable Long id,
            @RequestBody Account account) {

        return ResponseEntity.ok(
                accountService.updateAccountById(id, account)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(
            @PathVariable Long id) {
        accountService.deleteAccountById(id);
        return ResponseEntity.ok("Account deleted successfully");
    }

    @Value("${server.port}")
    private String port3;
    @GetMapping("/hello")
    public String hello(){
        return "the account port num register "+port3;
    }
}
