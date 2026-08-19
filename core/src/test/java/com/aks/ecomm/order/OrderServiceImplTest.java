package com.aks.ecomm.order;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.aks.ecomm.ResourceNotFoundException;
import com.aks.ecomm.product.Product;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OrderItemRepository orderItemRepository;

    @InjectMocks
    private OrderServiceImpl orderService;

    private Order order;

    @BeforeEach
    void setUp() {
        order = new Order();
        order.setId(1L);
        order.setStatus("PENDING");
        order.setOrderDate(LocalDateTime.now());
        order.setOrderItems(new ArrayList<>());
    }

    @Test
    void shouldGetAllOrders() {
        Order order2 = new Order();
        order2.setId(2L);
        order2.setStatus("SHIPPED");

        when(orderRepository.findAll()).thenReturn(List.of(order, order2));

        Iterable<Order> result = orderService.getAllOrders();

        assertNotNull(result);
        assertEquals(2, ((List<?>) result).size());
        verify(orderRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoOrdersExist() {
        when(orderRepository.findAll()).thenReturn(List.of());

        Iterable<Order> result = orderService.getAllOrders();

        assertNotNull(result);
        assertTrue(((List<?>) result).isEmpty());
        verify(orderRepository, times(1)).findAll();
    }

    @Test
    void shouldGetOrderById() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        Order result = orderService.getOrderById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("PENDING", result.getStatus());
        verify(orderRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenOrderNotFoundById() {
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> orderService.getOrderById(99L));

        assertEquals("Order not found with id 99", exception.getMessage());
        verify(orderRepository, times(1)).findById(99L);
    }

    @Test
    void shouldCreateOrder() {
        Order newOrder = new Order();
        newOrder.setStatus("CREATED");

        Order savedOrder = new Order();
        savedOrder.setId(3L);
        savedOrder.setStatus("CREATED");

        when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);

        Order result = orderService.createOrder(newOrder);

        assertNotNull(result);
        assertEquals(3L, result.getId());
        assertEquals("CREATED", result.getStatus());
        verify(orderRepository, times(1)).save(newOrder);
    }

    @Test
    void shouldUpdateOrder() {
        Order updatedOrder = new Order();
        updatedOrder.setStatus("CONFIRMED");

        Order savedOrder = new Order();
        savedOrder.setId(1L);
        savedOrder.setStatus("CONFIRMED");

        when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);

        Order result = orderService.updateOrder(1L, updatedOrder);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("CONFIRMED", result.getStatus());
        verify(orderRepository, times(1)).save(updatedOrder);
    }

    @Test
    void shouldDeleteOrder() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        Order result = orderService.deleteOrder(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("PENDING", result.getStatus());
        verify(orderRepository, times(1)).findById(1L);
        verify(orderRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentOrder() {
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> orderService.deleteOrder(99L));

        assertEquals("No order found with this id 99", exception.getMessage());
        verify(orderRepository, times(1)).findById(99L);
        verify(orderRepository, never()).deleteById(anyLong());
    }

    @Test
    void shouldAddOrderItem() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setPrice(999.99);

        OrderItem orderItem = new OrderItem();
        orderItem.setProduct(product);
        orderItem.setQuantity(1);
        orderItem.setPrice(999.99);

        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        Order result = orderService.addOrderItem(1L, orderItem);

        assertNotNull(result);
        assertTrue(result.getOrderItems().contains(orderItem));
        assertEquals(order, orderItem.getOrder());
        verify(orderRepository, times(1)).findById(1L);
        verify(orderRepository, times(1)).save(order);
    }

    @Test
    void shouldThrowExceptionWhenAddingItemToNonExistentOrder() {
        OrderItem orderItem = new OrderItem();

        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> orderService.addOrderItem(99L, orderItem));

        assertEquals("Order not found with id 99", exception.getMessage());
        verify(orderRepository, times(1)).findById(99L);
        verify(orderRepository, never()).save(any());
    }

    @Test
    void shouldRemoveOrderItem() {
        OrderItem orderItem = new OrderItem();
        orderItem.setId(10L);
        order.getOrderItems().add(orderItem);

        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        Order result = orderService.removeOrderItem(1L, 10L);

        assertNotNull(result);
        assertFalse(result.getOrderItems().stream().anyMatch(item -> item.getId() == 10L));
        verify(orderRepository, times(1)).findById(1L);
        verify(orderItemRepository, times(1)).deleteById(10L);
        verify(orderRepository, times(1)).save(order);
    }

    @Test
    void shouldReturnOrderWhenRemovingNonExistentOrderItem() {
        OrderItem orderItem = new OrderItem();
        orderItem.setId(10L);
        order.getOrderItems().add(orderItem);

        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        Order result = orderService.removeOrderItem(1L, 99L);

        assertNotNull(result);
        assertEquals(1, result.getOrderItems().size());
        verify(orderRepository, times(1)).findById(1L);
        verify(orderItemRepository, times(1)).deleteById(99L);
        verify(orderRepository, times(1)).save(order);
    }

    @Test
    void shouldThrowExceptionWhenRemovingItemFromNonExistentOrder() {
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> orderService.removeOrderItem(99L, 10L));

        assertEquals("Order not found with id 99", exception.getMessage());
        verify(orderRepository, times(1)).findById(99L);
        verify(orderItemRepository, never()).deleteById(anyLong());
    }
}
