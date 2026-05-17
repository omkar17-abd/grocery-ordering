package com.grocery.service;

import com.grocery.entity.GroceryItem;
import com.grocery.entity.Order;
import com.grocery.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    public Order createOrder(Order order) {
        order.setOrderDate(LocalDate.now());
        double total = order.getGroceryItems().stream()
            .mapToDouble(GroceryItem::getPrice).sum();
        order.setTotalPrice(total);
        return orderRepository.save(order);
    }

    public Order updateOrder(Long id, Order order) {
        Order existing = getOrderById(id);
        existing.setCustomer(order.getCustomer());
        existing.setGroceryItems(order.getGroceryItems());
        existing.setOrderDate(order.getOrderDate());
        double total = order.getGroceryItems().stream()
            .mapToDouble(GroceryItem::getPrice).sum();
        existing.setTotalPrice(total);
        return orderRepository.save(existing);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}