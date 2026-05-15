package com.hdfc.bank.account_service.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
@Table(name = "account")

public class Account{


    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column (name ="account_number",unique = true,nullable = false)
    private String accountNumber;

//    reference from user service And it is a complesiry requred same customerId;
    @Column (name ="customer_Id",nullable = false)
    private String customerId;


    @Column(name ="balance",nullable = false)
    private BigDecimal balance;

    @Column(name ="created_at",updatable = false)
    private String status;

@Column(name = "updated_at")
private LocalDateTime updateAt;

}
