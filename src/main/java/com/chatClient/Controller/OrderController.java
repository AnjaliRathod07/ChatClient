package com.chatClient.Controller;

import com.chatClient.entity.Order;
import com.chatClient.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@AllArgsConstructor
@RequestMapping("/api/orders")
@RestController
public class OrderController {
    private final OrderRepository orderRepository;

    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    @GetMapping("{/orderId}")
    public Order getOrderById(@PathVariable String OrderId){
        return orderRepository.findById()
    }
}
