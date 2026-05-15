package com.hdfc.commonService.client;

import com.hdfc.commonService.dto.AccountDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "ACCOUNTSERVICE")
public interface AccountClient {

    @GetMapping("/accounts/customer/{customerId}")
    List<AccountDto> getAccounts(@PathVariable String customerId);
}
