package com.shop.payment_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository repository;

    public Payment process(Payment req) {
        // Simulated payment logic
        boolean ok = req.getAmount() != null
                && req.getAmount() > 0
                && req.getMethod() != null
                && !req.getMethod().isBlank();

        Payment payment = Payment.builder()
                .orderId(req.getOrderId())
                .amount(req.getAmount())
                .method(req.getMethod())
                .status(ok ? "SUCCESS" : "FAILED")
                .transactionRef(UUID.randomUUID().toString())
                .paidAt(LocalDateTime.now())
                .build();

        return repository.save(payment);
    }

    public List<Payment> getAll() {
        return repository.findAll();
    }

    public Payment getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found: " + id));
    }

    public List<Payment> getByOrder(Long orderId) {
        return repository.findByOrderId(orderId);
    }
}