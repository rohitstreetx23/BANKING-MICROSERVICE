package com.hdfc.commonService.dto;

import lombok.Data;

@Data
public class LoanDto{
    private Long id;
    private String customerId;
    private String loanType;
    private Double amount;
    private String status;
}
