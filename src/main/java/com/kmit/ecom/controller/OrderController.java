package com.kmit.ecom.controller;

import com.kmit.ecom.dto.OrderRequest;
import com.kmit.ecom.entity.Order;
import com.kmit.ecom.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping
    public ResponseEntity<Order> create(@RequestBody OrderRequest request,
                                        Principal principal) {

        String user = principal.getName();
        Order order = service.createOrder(request, user);
        return ResponseEntity.ok(order);
    }

    @GetMapping
    public ResponseEntity<List<Order>> getOrders(
            Principal principal) {

        String user = principal.getName();
        return ResponseEntity.ok(service.getOrders(user));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(@PathVariable Long id,
                                              @RequestParam String status) {
        return ResponseEntity.ok(service.updateStatus(id, status));
    }
}
