package com.hdfc.commonService.dto;

import lombok.Data;

@Data
public class TransactionDto{
    private String id;
    private String customerId;
    private Double amount;
    private String transactionType;
    private String status;
}
