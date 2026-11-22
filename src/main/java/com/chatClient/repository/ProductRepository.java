package com.chatClient.repository;

import com.chatClient.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findbynamecontaining(String keyword);
}
