package com.hdfc.commonService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerSummaryDto {

    private String customerId;
    private UserDto user;
    private List<AccountDto> accounts;
    private List<LoanDto> loans;
    private List<TransactionDto> transactions;
}
