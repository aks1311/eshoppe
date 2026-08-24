package com.aks.ecomm.api;

import com.aks.ecomm.order.Order;
import com.aks.ecomm.order.OrderItem;
import com.aks.ecomm.order.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/api/public/order")
    public Iterable<Order> getOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/api/public/order/{id}")
    public Order getOrder(@PathVariable long id) {
        return orderService.getOrderById(id);
    }

    @PostMapping("/api/public/order")
    public Order createOrder(@Valid @RequestBody Order order) {
        return orderService.createOrder(order);
    }

    @PutMapping("/api/public/order/{id}")
    public Order updateOrder(@PathVariable long id, @Valid @RequestBody Order order) {
        return orderService.updateOrder(id, order);
    }

    @DeleteMapping("/api/public/order/{id}")
    public Order deleteOrder(@PathVariable long id) {
        return orderService.deleteOrder(id);
    }

    @PostMapping("/api/public/order/{orderId}/items")
    public Order addOrderItem(@PathVariable long orderId, @RequestBody OrderItem orderItem) {
        return orderService.addOrderItem(orderId, orderItem);
    }

    @DeleteMapping("/api/public/order/{orderId}/items/{orderItemId}")
    public Order removeOrderItem(@PathVariable long orderId, @PathVariable long orderItemId) {
        return orderService.removeOrderItem(orderId, orderItemId);
    }
}
