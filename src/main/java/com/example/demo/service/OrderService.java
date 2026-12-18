package com.example.demo.service;

import com.example.demo.entity.Order;
import java.util.List;
import java.util.Optional;

public interface OrderService {

    Order saveOrder(Order order);

    List<Order> getAllOrders();

    Optional<Order> getOrderById(Long id);

    Order updateOrder(Long id, Order order);

    void deleteOrder(Long id);
}