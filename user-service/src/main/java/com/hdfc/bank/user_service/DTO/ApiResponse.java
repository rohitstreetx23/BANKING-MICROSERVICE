package com.hdfc.bank.user_service.DTO;

import lombok.Builder;

@Builder
public class ApiResponse{

    private String message;
    private Boolean success;
    private String status;
}
