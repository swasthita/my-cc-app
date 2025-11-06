package com.myccapp.backend.service;

import com.myccapp.backend.entity.Customer;
import com.myccapp.backend.entity.Order;
import com.myccapp.backend.entity.OrderItem;
import com.myccapp.backend.entity.Product;
import com.myccapp.backend.repository.CustomerRepository;
import com.myccapp.backend.repository.OrderRepository;
import com.myccapp.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final ProductService productService;

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    @Transactional
    public Order createOrder(CreateOrderRequest request) {
        // Find customer
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + request.getCustomerId()));

        // Create new order
        Order order = new Order();
        order.setCustomer(customer);

        // Process order items
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (OrderItemRequest itemRequest : request.getItems()) {
            // Find product
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found with id: " + itemRequest.getProductId()));

            // Check inventory
            if (product.getInventory() < itemRequest.getQuantity()) {
                throw new RuntimeException("Insufficient inventory for product: " + product.getName());
            }

            // Create order item
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setPrice(product.getPrice());

            // Calculate subtotal
            BigDecimal subtotal = product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            orderItem.setSubtotal(subtotal);

            // Add to order items
            order.getItems().add(orderItem);

            // Update total amount
            totalAmount = totalAmount.add(subtotal);

            // Reduce inventory
            productService.reduceInventory(product.getId(), itemRequest.getQuantity());
        }

        // Set total amount
        order.setTotalAmount(totalAmount);

        // Save order
        return orderRepository.save(order);
    }

    // DTOs for order creation
    @lombok.Data
    public static class CreateOrderRequest {
        private Long customerId;
        private List<OrderItemRequest> items;
    }

    @lombok.Data
    public static class OrderItemRequest {
        private Long productId;
        private Integer quantity;
    }
}
