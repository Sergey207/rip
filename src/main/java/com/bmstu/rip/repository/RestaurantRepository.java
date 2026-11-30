package com.bmstu.rip.repository;

import com.bmstu.rip.entity.MenuItem;
import com.bmstu.rip.entity.Restaurant;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class RestaurantRepository {
    private final Map<Long, Restaurant> restaurants = new ConcurrentHashMap<>();
    private final Map<Long, MenuItem> menuItems = new ConcurrentHashMap<>();
    private final AtomicLong restaurantIdSeq = new AtomicLong(1);
    private final AtomicLong menuItemIdSeq = new AtomicLong(1);

    // === Restaurant ===
    public Restaurant saveRestaurant(Restaurant restaurant) {
        restaurant.setId(restaurantIdSeq.getAndIncrement());
        restaurants.put(restaurant.getId(), restaurant);
        return restaurant;
    }

    public List<Restaurant> findAllRestaurants() {
        return new ArrayList<>(restaurants.values());
    }

    public Optional<Restaurant> findRestaurantById(Long id) {
        return Optional.ofNullable(restaurants.get(id));
    }

    // === MenuItem ===
    public MenuItem saveMenuItem(MenuItem item) {
        item.setId(menuItemIdSeq.getAndIncrement());
        menuItems.put(item.getId(), item);
        restaurants.get(item.getRestaurantId()).getMenuItems().add(item);
        return item;
    }

    public List<MenuItem> findMenuByRestaurantId(Long restaurantId) {
        return menuItems.values().stream()
                .filter(m -> m.getRestaurantId().equals(restaurantId))
                .toList();
    }

    public Optional<MenuItem> findMenuItemById(Long id) {
        return Optional.ofNullable(menuItems.get(id));
    }
}