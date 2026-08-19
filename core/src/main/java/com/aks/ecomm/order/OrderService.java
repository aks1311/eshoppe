package com.aks.ecomm.order;

public interface OrderService {

    Iterable<Order> getAllOrders();

    Order getOrderById(long id);

    Order createOrder(Order order);

    Order updateOrder(long id, Order order);

    Order deleteOrder(long id);

    Order addOrderItem(long orderId, OrderItem orderItem);

    Order removeOrderItem(long orderId, long orderItemId);
}
