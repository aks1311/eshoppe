package com.aks.ecomm.order;

import com.aks.ecomm.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;

public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Override
    public Iterable<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order getOrderById(long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id " + id));
    }

    @Override
    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }

    @Override
    public Order updateOrder(long id, Order order) {
        order.setId(id);
        return orderRepository.save(order);
    }

    @Override
    public Order deleteOrder(long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No order found with this id " + id));
        orderRepository.deleteById(id);
        return order;
    }

    @Override
    public Order addOrderItem(long orderId, OrderItem orderItem) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id " + orderId));
        orderItem.setOrder(order);
        order.getOrderItems().add(orderItem);
        return orderRepository.save(order);
    }

    @Override
    public Order removeOrderItem(long orderId, long orderItemId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id " + orderId));
        orderItemRepository.deleteById(orderItemId);
        order.getOrderItems().removeIf(item -> item.getId() == orderItemId);
        return orderRepository.save(order);
    }
}
