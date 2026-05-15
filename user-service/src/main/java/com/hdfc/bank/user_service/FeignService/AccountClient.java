//package com.hdfc.bank.user_service.FeignService;
//
//
//import com.hdfc.bank.account_service.Entity.Account;
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@FeignClient(name = "ACCOUNTSERVICE")
//public interface  AccountClient{
//@PostMapping("/accounts")
//public  Account CreateAccount( @RequestBody Account account);
//
////=========PUT METHOD======>
//@PutMapping("/accounts/{id}")
//Account updateAccount(@PathVariable @RequestBody Long id,Account account);
//
//
////========GET METHOD=======>
//@GetMapping("/accounts/users")
//List<Account >getAllAccounts();
//
//
////    =========GEt by customer ID
//@GetMapping("/accounts/customer/{customerId}")
//List<Account>getByCustomerId(@PathVariable String customerId);
//
//
////===============DELETE METHOD======>
//@DeleteMapping(name = "/accounts/{id}")
//void deleteAccount(@PathVariable Long id);
//}
//
//
//
