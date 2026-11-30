package com.bmstu.rip.dto.response;

import com.bmstu.rip.entity.Restaurant;

public class RestaurantResponse {
    private Long id;
    private String name;
    private String address;
    private String description;
    private boolean isOpen;

    public static RestaurantResponse fromEntity(Restaurant r) {
        RestaurantResponse resp = new RestaurantResponse();
        resp.id = r.getId();
        resp.name = r.getName();
        resp.address = r.getAddress();
        resp.description = r.getDescription();
        resp.isOpen = r.isOpen();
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }
}