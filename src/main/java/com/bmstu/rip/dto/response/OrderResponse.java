package com.bmstu.rip.dto.response;

import com.bmstu.rip.entity.FoodOrder;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class OrderResponse {
    private Long id;
    private Long customerId;
    private Long restaurantId;
    private String status;
    private String deliveryAddress;
    private Double totalCost;
    private LocalDateTime createdAt;
    private List<OrderItemResponse> items;

    public static OrderResponse fromEntity(FoodOrder o) {
        OrderResponse resp = new OrderResponse();
        resp.id = o.getId();
        resp.customerId = o.getCustomerId();
        resp.restaurantId = o.getRestaurantId();
        resp.status = o.getStatus();
        resp.deliveryAddress = o.getDeliveryAddress();
        resp.totalCost = o.getTotalCost();
        resp.createdAt = o.getCreatedAt();
        resp.items = o.getItems().stream()
                .map(OrderItemResponse::fromEntity)
                .collect(Collectors.toList());
        return resp;
    }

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
    public List<OrderItemResponse> getItems() { return items; }
    public void setItems(List<OrderItemResponse> items) { this.items = items; }
}