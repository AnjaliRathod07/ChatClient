package com.chatClient.config;

import com.chatClient.entity.Order;
import com.chatClient.entity.Product;
import com.chatClient.repository.OrderRepository;
import com.chatClient.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    public DataLoader(OrderRepository orderRepository,ProductRepository productRepository){
        this.orderRepository=orderRepository;
        this.productRepository=productRepository;
    }
    @Override
    public void run(String... args) {
        if (orderRepository.count() == 0) {
            orderRepository.saveAll(List.of(
                    new Order("ORD-101", "Anjali", "Wireless Earbuds", "SHIPPED", "Arriving tomorrow via BlueDart"),
                    new Order("ORD-102", "Rahul", "Mechanical Keyboard", "PROCESSING", "Packing at Nagpur warehouse"),
                    new Order("ORD-103", "Priya", "USB-C Hub", "DELIVERED", "Delivered on 18 Nov 2026")
            ));
        }
        if (productRepository.count() == 0) {
            productRepository.saveAll(List.of(
                    new Product(null, "Wireless Earbuds", "Electronics", 2499.0, 15),
                    new Product(null, "Mechanical Keyboard", "Electronics", 4999.0, 8),
                    new Product(null, "USB-C Hub", "Accessories", 1299.0, 0)
            ));
        }
        System.out.println(">>> Sample ShopSphere data loaded into H2!");
    }
}
