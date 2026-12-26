package com.shop.order_service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;
    private final UserClient userClient;
    private final ProductClient productClient;

    public Order placeOrder(Order order) {
        // 1. Validate user exists
        try {
            userClient.getUser(order.getUserId());
        } catch (Exception e) {
            throw new RuntimeException("Invalid user id: " + order.getUserId());
        }

        // 2. Fetch product and compute total
        Map<String, Object> product;
        try {
            ResponseEntity<Map<String, Object>> resp = productClient.getProduct(order.getProductId());
            product = resp.getBody();
        } catch (Exception e) {
            throw new RuntimeException("Invalid product id: " + order.getProductId());
        }

        if (product == null) {
            throw new RuntimeException("Product not found: " + order.getProductId());
        }

        double price = ((Number) product.get("price")).doubleValue();
        order.setTotalAmount(price * order.getQuantity());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDateTime.now());

        return repository.save(order);
    }

    public List<Order> getAll() {
        return repository.findAll();
    }

    public Order getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id));
    }

    public List<Order> getByUser(Long userId) {
        return repository.findByUserId(userId);
    }

    public Order updateStatus(Long id, String status) {
        Order o = getById(id);
        o.setStatus(status);
        return repository.save(o);
    }

    public void delete(Long id) {
        Order o = getById(id);
        repository.delete(o);
    }
}