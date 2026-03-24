package com.kmit.ecom.service;

import com.kmit.ecom.dto.OrderRequest;
import com.kmit.ecom.entity.Order;
import com.kmit.ecom.entity.OrderItem;
import com.kmit.ecom.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;

    public Order createOrder(OrderRequest request, String userId) {

        List<OrderItem> items = request.getItems().stream().map(i ->
                OrderItem.builder()
                        .productId(i.getProductId())
                        .quantity(i.getQuantity())
                        .price(i.getPrice())
                        .build()
        ).toList();

        BigDecimal total = items.stream()
                .map(i -> i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = Order.builder()
                .userId(userId)
                .status("CREATED")
                .totalAmount(total)
                .createdAt(LocalDateTime.now())
                .build();

        items.forEach(i -> i.setOrder(order));
        order.setItems(items);

        return repository.save(order);
    }

    public List<Order> getOrders(String userId) {
        return repository.findByUserId(userId);
    }

    public Order updateStatus(Long id, String status) {
        Order order = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);
        return repository.save(order);
    }
}
