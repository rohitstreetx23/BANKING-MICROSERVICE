package com.hdfc.bank.user_service.DTO;

import lombok.Data;

@Data
public class UserResponseDto{

    private Long id;
    private String customerId;
    private String name;
    private String email;
}
