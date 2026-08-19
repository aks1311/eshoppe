package com.aks.ecomm.cart;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.aks.ecomm.ResourceNotFoundException;
import com.aks.ecomm.product.Product;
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
class CartServiceImplTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private CartItemRepository cartItemRepository;

    @InjectMocks
    private CartServiceImpl cartService;

    private Cart cart;

    @BeforeEach
    void setUp() {
        cart = new Cart();
        cart.setId(1L);
        cart.setCartItems(new ArrayList<>());
    }

    @Test
    void shouldGetAllCarts() {
        Cart cart2 = new Cart();
        cart2.setId(2L);

        when(cartRepository.findAll()).thenReturn(List.of(cart, cart2));

        Iterable<Cart> result = cartService.getAllCarts();

        assertNotNull(result);
        assertEquals(2, ((List<?>) result).size());
        verify(cartRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoCartsExist() {
        when(cartRepository.findAll()).thenReturn(List.of());

        Iterable<Cart> result = cartService.getAllCarts();

        assertNotNull(result);
        assertTrue(((List<?>) result).isEmpty());
        verify(cartRepository, times(1)).findAll();
    }

    @Test
    void shouldGetCartById() {
        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));

        Cart result = cartService.getCartById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(cartRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenCartNotFoundById() {
        when(cartRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> cartService.getCartById(99L));

        assertEquals("Cart not found with id 99", exception.getMessage());
        verify(cartRepository, times(1)).findById(99L);
    }

    @Test
    void shouldCreateCart() {
        Cart newCart = new Cart();

        Cart savedCart = new Cart();
        savedCart.setId(3L);

        when(cartRepository.save(any(Cart.class))).thenReturn(savedCart);

        Cart result = cartService.createCart(newCart);

        assertNotNull(result);
        assertEquals(3L, result.getId());
        verify(cartRepository, times(1)).save(newCart);
    }

    @Test
    void shouldDeleteCart() {
        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));

        Cart result = cartService.deleteCart(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(cartRepository, times(1)).findById(1L);
        verify(cartRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentCart() {
        when(cartRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> cartService.deleteCart(99L));

        assertEquals("No cart found with this id 99", exception.getMessage());
        verify(cartRepository, times(1)).findById(99L);
        verify(cartRepository, never()).deleteById(anyLong());
    }

    @Test
    void shouldAddCartItem() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");

        CartItem cartItem = new CartItem();
        cartItem.setProduct(product);
        cartItem.setQuantity(2);

        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));
        when(cartRepository.save(any(Cart.class))).thenReturn(cart);

        Cart result = cartService.addCartItem(1L, cartItem);

        assertNotNull(result);
        assertTrue(result.getCartItems().contains(cartItem));
        assertEquals(cart, cartItem.getCart());
        verify(cartRepository, times(1)).findById(1L);
        verify(cartRepository, times(1)).save(cart);
    }

    @Test
    void shouldThrowExceptionWhenAddingItemToNonExistentCart() {
        CartItem cartItem = new CartItem();

        when(cartRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> cartService.addCartItem(99L, cartItem));

        assertEquals("Cart not found with id 99", exception.getMessage());
        verify(cartRepository, times(1)).findById(99L);
        verify(cartRepository, never()).save(any());
    }

    @Test
    void shouldRemoveCartItem() {
        CartItem cartItem = new CartItem();
        cartItem.setId(10L);
        cart.getCartItems().add(cartItem);

        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));
        when(cartRepository.save(any(Cart.class))).thenReturn(cart);

        Cart result = cartService.removeCartItem(1L, 10L);

        assertNotNull(result);
        assertFalse(result.getCartItems().stream().anyMatch(item -> item.getId() == 10L));
        verify(cartRepository, times(1)).findById(1L);
        verify(cartItemRepository, times(1)).deleteById(10L);
        verify(cartRepository, times(1)).save(cart);
    }

    @Test
    void shouldReturnCartWhenRemovingNonExistentCartItem() {
        CartItem cartItem = new CartItem();
        cartItem.setId(10L);
        cart.getCartItems().add(cartItem);

        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));
        when(cartRepository.save(any(Cart.class))).thenReturn(cart);

        Cart result = cartService.removeCartItem(1L, 99L);

        assertNotNull(result);
        assertEquals(1, result.getCartItems().size());
        verify(cartRepository, times(1)).findById(1L);
        verify(cartItemRepository, times(1)).deleteById(99L);
        verify(cartRepository, times(1)).save(cart);
    }

    @Test
    void shouldThrowExceptionWhenRemovingItemFromNonExistentCart() {
        when(cartRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> cartService.removeCartItem(99L, 10L));

        assertEquals("Cart not found with id 99", exception.getMessage());
        verify(cartRepository, times(1)).findById(99L);
        verify(cartItemRepository, never()).deleteById(anyLong());
    }

    @Test
    void shouldUpdateCartItemQuantity() {
        CartItem cartItem = new CartItem();
        cartItem.setId(10L);
        cartItem.setQuantity(1);
        cart.getCartItems().add(cartItem);

        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));
        when(cartRepository.save(any(Cart.class))).thenReturn(cart);

        Cart result = cartService.updateCartItemQuantity(1L, 10L, 5);

        assertNotNull(result);
        assertEquals(5, cartItem.getQuantity());
        verify(cartRepository, times(1)).findById(1L);
        verify(cartRepository, times(1)).save(cart);
    }

    @Test
    void shouldThrowExceptionWhenUpdatingQuantityForNonExistentCart() {
        when(cartRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> cartService.updateCartItemQuantity(99L, 10L, 5));

        assertEquals("Cart not found with id 99", exception.getMessage());
        verify(cartRepository, times(1)).findById(99L);
        verify(cartRepository, never()).save(any());
    }

    @Test
    void shouldThrowExceptionWhenUpdatingQuantityForNonExistentCartItem() {
        CartItem cartItem = new CartItem();
        cartItem.setId(10L);
        cart.getCartItems().add(cartItem);

        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> cartService.updateCartItemQuantity(1L, 99L, 5));

        assertEquals("Cart item not found with id 99", exception.getMessage());
        verify(cartRepository, times(1)).findById(1L);
        verify(cartRepository, never()).save(any());
    }
}
