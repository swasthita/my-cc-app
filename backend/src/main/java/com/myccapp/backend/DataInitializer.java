package com.myccapp.backend;

import com.myccapp.backend.entity.Customer;
import com.myccapp.backend.entity.Product;
import com.myccapp.backend.repository.CustomerRepository;
import com.myccapp.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    @Override
    public void run(String... args) throws Exception {
        // Check if data already exists
        if (productRepository.count() == 0) {
            initializeProducts();
            log.info("Sample products initialized");
        }

        if (customerRepository.count() == 0) {
            initializeCustomers();
            log.info("Sample customers initialized");
        }
    }

    private void initializeProducts() {
        // Create 10 sample products
        Product[] products = {
            new Product(null, "Laptop", "High-performance laptop with 16GB RAM", new BigDecimal("999.99"), 50, "Electronics"),
            new Product(null, "Smartphone", "Latest model smartphone with 128GB storage", new BigDecimal("699.99"), 100, "Electronics"),
            new Product(null, "Headphones", "Wireless noise-cancelling headphones", new BigDecimal("199.99"), 75, "Electronics"),
            new Product(null, "Office Chair", "Ergonomic office chair with lumbar support", new BigDecimal("299.99"), 30, "Furniture"),
            new Product(null, "Desk", "Standing desk with adjustable height", new BigDecimal("499.99"), 20, "Furniture"),
            new Product(null, "Monitor", "27-inch 4K UHD monitor", new BigDecimal("399.99"), 40, "Electronics"),
            new Product(null, "Keyboard", "Mechanical keyboard with RGB lighting", new BigDecimal("149.99"), 60, "Electronics"),
            new Product(null, "Mouse", "Wireless ergonomic mouse", new BigDecimal("59.99"), 80, "Electronics"),
            new Product(null, "Bookshelf", "5-tier wooden bookshelf", new BigDecimal("179.99"), 25, "Furniture"),
            new Product(null, "Desk Lamp", "LED desk lamp with adjustable brightness", new BigDecimal("49.99"), 90, "Furniture")
        };

        for (Product product : products) {
            productRepository.save(product);
        }
    }

    private void initializeCustomers() {
        // Create 3 sample customers
        Customer[] customers = {
            new Customer(null, "John", "Doe", "john.doe@example.com", "+1-555-0101", "123 Main St, New York, NY 10001"),
            new Customer(null, "Jane", "Smith", "jane.smith@example.com", "+1-555-0102", "456 Oak Ave, Los Angeles, CA 90001"),
            new Customer(null, "Bob", "Johnson", "bob.johnson@example.com", "+1-555-0103", "789 Pine Rd, Chicago, IL 60601")
        };

        for (Customer customer : customers) {
            customerRepository.save(customer);
        }
    }
}
