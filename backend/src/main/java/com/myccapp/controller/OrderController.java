package com.myccapp.controller;

import com.myccapp.model.Order;
import com.myccapp.service.OrderService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @GetMapping("/customer/{email}")
    public ResponseEntity<List<Order>> getOrdersByEmail(@PathVariable String email) {
        return ResponseEntity.ok(orderService.getOrdersByEmail(email));
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(
            @RequestHeader(value = "X-Session-ID", defaultValue = "default") String sessionId,
            @RequestBody CreateOrderRequest request) {
        Order order = orderService.createOrder(
                sessionId,
                request.getCustomerName(),
                request.getCustomerEmail(),
                request.getShippingAddress());
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(
            @PathVariable Long id,
            @RequestBody UpdateStatusRequest request) {
        return ResponseEntity.ok(
                orderService.updateOrderStatus(id, request.getStatus()));
    }

    @Data
    public static class CreateOrderRequest {
        private String customerName;
        private String customerEmail;
        private String shippingAddress;
    }

    @Data
    public static class UpdateStatusRequest {
        private Order.OrderStatus status;
    }
}
