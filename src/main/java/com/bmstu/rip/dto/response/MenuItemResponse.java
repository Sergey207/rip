package com.bmstu.rip.dto.response;

import com.bmstu.rip.entity.MenuItem;

public class MenuItemResponse {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String category;
    private boolean available;
    private Long restaurantId;

    public static MenuItemResponse fromEntity(MenuItem m) {
        MenuItemResponse resp = new MenuItemResponse();
        resp.id = m.getId();
        resp.name = m.getName();
        resp.description = m.getDescription();
        resp.price = m.getPrice();
        resp.category = m.getCategory();
        resp.available = m.isAvailable();
        resp.restaurantId = m.getRestaurantId();
        return resp;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }
}