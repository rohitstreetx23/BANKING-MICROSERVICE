package com.hdfc.commonService.dto;

import lombok.Data;

@Data
public class AccountDto{
    private Long id;
    private String customerId;
    private String accountType;
    private Double balance;
    private String status;
}
