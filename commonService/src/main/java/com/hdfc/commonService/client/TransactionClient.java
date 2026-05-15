package com.hdfc.commonService.client;

import com.hdfc.commonService.dto.TransactionDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "TRANSACTIONSERVICE")
public interface TransactionClient {

    @GetMapping("/transactions/customer/{customerId}")
    List<TransactionDto> getTransactions(@PathVariable String customerId);
}
