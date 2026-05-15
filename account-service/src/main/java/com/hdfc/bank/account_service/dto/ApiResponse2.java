package com.hdfc.bank.account_service.dto;

import lombok.Builder;


@Builder
public class ApiResponse2 {
    private String message;
    private boolean success;
    private String status;

    }

