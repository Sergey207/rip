package com.bmstu.rip.repository;

import com.bmstu.rip.entity.FoodOrder;
import com.bmstu.rip.entity.FoodOrderItem;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class OrderRepository {
    private final Map<Long, FoodOrder> orders = new ConcurrentHashMap<>();
    private final Map<Long, FoodOrderItem> orderItems = new ConcurrentHashMap<>();
    private final AtomicLong orderIdSeq = new AtomicLong(1);
    private final AtomicLong orderItemIdSeq = new AtomicLong(1);

    public FoodOrder saveOrder(FoodOrder order) {
        order.setId(orderIdSeq.getAndIncrement());
        orders.put(order.getId(), order);
        return order;
    }

    public Optional<FoodOrder> findOrderById(Long id) {
        return Optional.ofNullable(orders.get(id));
    }

    public List<FoodOrder> findOrdersByCustomerId(Long customerId) {
        return orders.values().stream()
                .filter(o -> o.getCustomerId().equals(customerId))
                .toList();
    }

    public FoodOrder updateOrder(FoodOrder order) {
        orders.put(order.getId(), order);
        return order;
    }

    public FoodOrderItem saveOrderItem(FoodOrderItem item) {
        item.setId(orderItemIdSeq.getAndIncrement());
        orderItems.put(item.getId(), item);
        orders.get(item.getOrderId()).getItems().add(item);
        return item;
    }
}