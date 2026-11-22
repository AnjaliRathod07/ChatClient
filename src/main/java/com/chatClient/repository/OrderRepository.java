package com.chatClient.repository;

import com.chatClient.entity.Order;
import com.chatClient.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,String> {
//    List<Product> findbyId(String keyword);

}
