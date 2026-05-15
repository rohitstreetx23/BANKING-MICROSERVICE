package com.hdfc.commonService.client;

import com.hdfc.commonService.dto.LoanDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "LOANSERVICE")
public interface LoanClient {

    @GetMapping("/loans/customer/{customerId}")
    List<LoanDto> getLoans(@PathVariable String customerId);
}
