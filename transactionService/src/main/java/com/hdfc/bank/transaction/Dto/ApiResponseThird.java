package com.hdfc.bank.transaction.Dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponseThird{
    private String Message;
    private boolean success;
    private String Status;



}
