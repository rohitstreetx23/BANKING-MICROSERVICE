package com.HDFC.LoanService.Entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name ="loans")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //PRIMARY KEY

    @Column(name ="customer_id", nullable = false)
    private String customerId; // Linked to User customerId

    @Column(nullable = false)
    private String loanType; // Home, Personal, Business, Car, etc.

    @Column(nullable = false)
    private Double loanAmount;

    @Column(nullable = false)
    private Double interestRate;

    @Column(nullable = false)
    private Integer tenureMonths; // Duration of loan in months

    @Column(nullable = false)
    private String status; // APPROVED / REJECTED / ACTIVE / CLOSED

    private LocalDate sanctionDate; // When loan was approved

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt; // Auto store when created


    }
