package com.bmstu.rip.service;

import com.bmstu.rip.dto.request.CreateOrderRequest;
import com.bmstu.rip.dto.request.UpdateOrderStatusRequest;
import com.bmstu.rip.dto.response.OrderResponse;
import com.bmstu.rip.entity.FoodOrder;
import com.bmstu.rip.entity.FoodOrderItem;
import com.bmstu.rip.entity.MenuItem;
import com.bmstu.rip.exception.BusinessException;
import com.bmstu.rip.exception.ResourceNotFoundException;
import com.bmstu.rip.repository.OrderRepository;
import com.bmstu.rip.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final RestaurantRepository restaurantRepository;

    public OrderService(OrderRepository orderRepository, RestaurantRepository restaurantRepository) {
        this.orderRepository = orderRepository;
        this.restaurantRepository = restaurantRepository;
    }

    /**
     * Бизнес-операция: создание заказа с проверкой:
     * 1) Ресторан существует и открыт
     * 2) Все блюда существуют и принадлежат этому ресторану
     * 3) Все блюда доступны
     */
    public OrderResponse createOrder(CreateOrderRequest req) {
        // Проверка ресторана
        var restaurant = restaurantRepository.findRestaurantById(req.getRestaurantId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Ресторан не найден: " + req.getRestaurantId()));

        if (!restaurant.isOpen()) {
            throw new BusinessException("Ресторан закрыт, оформление заказа невозможно");
        }

        // Создаём заказ
        FoodOrder order = new FoodOrder();
        order.setCustomerId(req.getCustomerId());
        order.setRestaurantId(req.getRestaurantId());
        order.setDeliveryAddress(req.getDeliveryAddress());
        FoodOrder savedOrder = orderRepository.saveOrder(order);

        double total = 0.0;

        // Добавляем позиции с проверками
        for (var itemReq : req.getItems()) {
            MenuItem menuItem = restaurantRepository.findMenuItemById(itemReq.getMenuItemId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Блюдо не найдено: " + itemReq.getMenuItemId()));

            if (!menuItem.getRestaurantId().equals(req.getRestaurantId())) {
                throw new BusinessException(
                        "Блюдо '" + menuItem.getName() + "' не принадлежит выбранному ресторану");
            }

            if (!menuItem.isAvailable()) {
                throw new BusinessException(
                        "Блюдо '" + menuItem.getName() + "' недоступно для заказа");
            }

            FoodOrderItem orderItem = new FoodOrderItem();
            orderItem.setOrderId(savedOrder.getId());
            orderItem.setMenuItemId(menuItem.getId());
            orderItem.setQuantity(itemReq.getQuantity());
            orderItem.setPrice(menuItem.getPrice());
            orderRepository.saveOrderItem(orderItem);

            total += menuItem.getPrice() * itemReq.getQuantity();
        }

        savedOrder.setTotalCost(total);
        orderRepository.updateOrder(savedOrder);

        return OrderResponse.fromEntity(savedOrder);
    }

    public OrderResponse getOrderById(Long id) {
        FoodOrder order = orderRepository.findOrderById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Заказ не найден: " + id));
        return OrderResponse.fromEntity(order);
    }

    public List<OrderResponse> getOrdersByCustomerId(Long customerId) {
        return orderRepository.findOrdersByCustomerId(customerId).stream()
                .map(OrderResponse::fromEntity)
                .toList();
    }

    public OrderResponse updateOrderStatus(Long id, UpdateOrderStatusRequest req) {
        FoodOrder order = orderRepository.findOrderById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Заказ не найден: " + id));

        List<String> validStatuses = List.of("CREATED", "CONFIRMED", "DELIVERING", "DELIVERED", "CANCELLED");
        if (!validStatuses.contains(req.getStatus())) {
            throw new BusinessException("Недопустимый статус: " + req.getStatus());
        }

        order.setStatus(req.getStatus());
        orderRepository.updateOrder(order);
        return OrderResponse.fromEntity(order);
    }
}