package com.monocart.order.service;

import com.monocart.order.entity.Order;

import java.util.List;

public interface OrderService {
    Order createOrder(Order order);
    List<Order> getOrdersByUserId(Long userId);
    Order getOrderById(Long id);
}

