package com.shop.order_service;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "User ID required")
    @Column(nullable = false)
    private Long userId;

    @NotNull(message = "Product ID required")
    @Column(nullable = false)
    private Long productId;

    @NotNull
    @Min(value = 1, message = "Quantity must be at least 1")
    @Column(nullable = false)
    private Integer quantity;

    private Double totalAmount;

    private String status;  // PLACED, PAID, CANCELLED

    private LocalDateTime orderDate;
}
