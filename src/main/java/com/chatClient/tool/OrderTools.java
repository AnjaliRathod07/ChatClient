package com.chatClient.tool;

import com.chatClient.entity.Order;
import com.chatClient.entity.Product;
import com.chatClient.repository.OrderRepository;
import com.chatClient.repository.ProductRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class OrderTools {

   private final OrderRepository orderRepository;
   private final ProductRepository productRepository;
   public OrderTools(OrderRepository orderRepository,ProductRepository productRepository){
       this.orderRepository=orderRepository;
       this.productRepository=productRepository;
   }

    @Tool(description = "Get the current delivery status of a ShopSphere order using its order ID")
    @Transactional(readOnly = true)
    public String getOrderStatus(
            @ToolParam(description = "The unique order ID, for example ORD-101") String orderId) {

        System.out.println(">>> AI called getOrderStatus() for: " + orderId);
       return orderRepository.findById(orderId.toUpperCase()).map(o -> String.format("Order %s (%s) for %s is currently %s. Details: %s",
                       o.getOrderId(), o.getProductName(), o.getCustomerName(), o.getStatus(), o.getTrackingDetails()))
               .orElse("Order not found: " + orderId);
    }
    public String searchProduct(
            @ToolParam(description = "Product name or keyword to search for, e.g. Keyboard or Earbuds") String keyword) {
       System.out.println(">>AI called searchproduct()"+ keyword);
        List<Product>products=productRepository.findByNameContainingIgnoreCase(keyword);
        if(products.isEmpty()){
            return "No Product Found"+ keyword;
        }
        return products.stream().map(p->String.format("%s (%s) - Rs. %.2f | Stock: %d",p.getName(),p.getCategory(),p.getStockQuantity()))
                .collect(Collectors.joining("\n"));

        }
        public String cancelOrder(
                @ToolParam(description = "The unique order ID to cancel, for example ORD-102") String orderId) {
            System.out.println("AI Called Cancel Order For" + orderId);
            Order order = orderRepository.findById(orderId.toUpperCase()).orElse(null);
            if (order == null) {
                return "order not Found:" + orderId;
            }
            if ("SHIPPED".equalsIgnoreCase(order.getStatus()) || "DELIVERED".equalsIgnoreCase(order.getStatus())) {
                return "Cannot cancel order " + orderId + " because it is already " + order.getStatus() + ".";
            }
            order.setStatus("CANCELLED");
            order.setTrackingDetails("Cancelled by customer via ShopSphere AI");
            orderRepository.save(order);
            return "Order " + orderId + " has been successfully cancelled.";
        }
}