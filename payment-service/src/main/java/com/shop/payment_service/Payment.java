package com.shop.payment_service;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Order ID required")
    @Column(nullable = false)
    private Long orderId;

    @NotNull
    @Positive(message = "Amount must be positive")
    @Column(nullable = false)
    private Double amount;

    @NotBlank(message = "Payment method required")
    private String method;  // CARD / UPI / NETBANKING

    private String status;  // SUCCESS / FAILED

    private String transactionRef;

    private LocalDateTime paidAt;
}