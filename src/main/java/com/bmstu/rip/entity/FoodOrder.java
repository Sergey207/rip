package com.bmstu.rip.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FoodOrder {
    private Long id;
    private Long customerId;
    private Long restaurantId;
    private String status; // CREATED, CONFIRMED, DELIVERING, DELIVERED, CANCELLED
    private String deliveryAddress;
    private Double totalCost;
    private LocalDateTime createdAt;
    private List<FoodOrderItem> items = new ArrayList<>();

    public FoodOrder() {}

    public FoodOrder(Long id, Long customerId, Long restaurantId, String deliveryAddress) {
        this.id = id;
        this.customerId = customerId;
        this.restaurantId = restaurantId;
        this.deliveryAddress = deliveryAddress;
        this.status = "CREATED";
        this.createdAt = LocalDateTime.now();
        this.totalCost = 0.0;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public Long getRestaurantId() { return restaurantId; }
    public void setRestaurantId(Long restaurantId) { this.restaurantId = restaurantId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    public Double getTotalCost() { return totalCost; }
    public void setTotalCost(Double totalCost) { this.totalCost = totalCost; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public List<FoodOrderItem> getItems() { return items; }
    public void setItems(List<FoodOrderItem> items) { this.items = items; }
}