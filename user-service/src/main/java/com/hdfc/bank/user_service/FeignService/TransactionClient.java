//package com.hdfc.bank.user_service.FeignService;
//
//import com.hdfc.bank.transacationService.Entity.Transcation;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@FeignClient(name = "TRANSACTIONSERVICE")
//public interface TransactionClient {
//
//
////>>>>>>====POST TEST===========>>>
//    @PostMapping("/transactions")
//    Transcation createPost(@RequestBody Transcation transcation);
//
////>>>>>===GET ALL Transaction by ID
//    @GetMapping("/transactions/customer/{customerId}")
//    List<Transcation> getTransactionsByCustomerId(
//            @PathVariable("customerId") String customerId
//    );
//
////GET ALL Transactions
//@GetMapping("/transactions/{id}")
//    List<Transcation>GetAllTransactionById(@PathVariable String id);
//
////Update By Transactions
//
//    @PutMapping("/transactions/{id}")
//    List<Transcation>UpdateTransactionById(@PathVariable String id, @RequestBody Transcation transcation);
//
//
////Delete By Transactions
//    @DeleteMapping("transactions/{id}")
//    List<Transcation>DeleteTransactionById(@RequestBody String id );
//
//}
