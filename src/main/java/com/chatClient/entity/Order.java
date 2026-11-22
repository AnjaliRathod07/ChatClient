package com.chatClient.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
private String orderId; // e.g., "ORD-101"
private String customerName;
private String productName;
private String status;  // e.g., "PROCESSING", "SHIPPED", "DELIVERED", "CANCELLED"
private String trackingDetails;
}
