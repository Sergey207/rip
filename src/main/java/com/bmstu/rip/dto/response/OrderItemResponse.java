package com.bmstu.rip.dto.response;

import com.bmstu.rip.entity.FoodOrderItem;

public class OrderItemResponse {
    private Long id;
    private Long menuItemId;
    private Integer quantity;
    private Double price;

    public static OrderItemResponse fromEntity(FoodOrderItem i) {
        OrderItemResponse resp = new OrderItemResponse();
        resp.id = i.getId();
        resp.menuItemId = i.getMenuItemId();
        resp.quantity = i.getQuantity();
        resp.price = i.getPrice();
        return resp;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getMenuItemId() { return menuItemId; }
    public void setMenuItemId(Long menuItemId) { this.menuItemId = menuItemId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}