package com.bmstu.rip.service;

import com.bmstu.rip.dto.request.CreateMenuItemRequest;
import com.bmstu.rip.dto.request.CreateRestaurantRequest;
import com.bmstu.rip.dto.response.MenuItemResponse;
import com.bmstu.rip.dto.response.RestaurantResponse;
import com.bmstu.rip.entity.MenuItem;
import com.bmstu.rip.entity.Restaurant;
import com.bmstu.rip.exception.ResourceNotFoundException;
import com.bmstu.rip.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {
    private final RestaurantRepository repository;

    public RestaurantService(RestaurantRepository repository) {
        this.repository = repository;
    }

    public RestaurantResponse createRestaurant(CreateRestaurantRequest req) {
        Restaurant restaurant = new Restaurant();
        restaurant.setName(req.getName());
        restaurant.setAddress(req.getAddress());
        restaurant.setDescription(req.getDescription());
        restaurant.setOpen(req.isOpen());
        return RestaurantResponse.fromEntity(repository.saveRestaurant(restaurant));
    }

    public List<RestaurantResponse> getAllRestaurants() {
        return repository.findAllRestaurants().stream()
                .map(RestaurantResponse::fromEntity)
                .toList();
    }

    public RestaurantResponse getRestaurantById(Long id) {
        Restaurant r = repository.findRestaurantById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ресторан не найден: " + id));
        return RestaurantResponse.fromEntity(r);
    }

    public MenuItemResponse addMenuItem(Long restaurantId, CreateMenuItemRequest req) {
        repository.findRestaurantById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Ресторан не найден: " + restaurantId));

        MenuItem item = new MenuItem();
        item.setName(req.getName());
        item.setDescription(req.getDescription());
        item.setPrice(req.getPrice());
        item.setCategory(req.getCategory());
        item.setAvailable(req.isAvailable());
        item.setRestaurantId(restaurantId);
        return MenuItemResponse.fromEntity(repository.saveMenuItem(item));
    }

    public List<MenuItemResponse> getMenuByRestaurantId(Long restaurantId) {
        repository.findRestaurantById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Ресторан не найден: " + restaurantId));
        return repository.findMenuByRestaurantId(restaurantId).stream()
                .map(MenuItemResponse::fromEntity)
                .toList();
    }
}