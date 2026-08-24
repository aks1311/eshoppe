package com.aks.ecomm.cart;

import com.aks.ecomm.ResourceNotFoundException;

public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    private final CartItemRepository cartItemRepository;

    public CartServiceImpl(CartRepository cartRepository, CartItemRepository cartItemRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
    }

    @Override
    public Iterable<Cart> getAllCarts() {
        return cartRepository.findAll();
    }

    @Override
    public Cart getCartById(long id) {
        return cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found with id " + id));
    }

    @Override
    public Cart createCart(Cart cart) {
        return cartRepository.save(cart);
    }

    @Override
    public Cart deleteCart(long id) {
        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No cart found with this id " + id));
        cartRepository.deleteById(id);
        return cart;
    }

    @Override
    public Cart addCartItem(long cartId, CartItem cartItem) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found with id " + cartId));
        cartItem.setCart(cart);
        cart.getCartItems().add(cartItem);
        return cartRepository.save(cart);
    }

    @Override
    public Cart removeCartItem(long cartId, long cartItemId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found with id " + cartId));
        cartItemRepository.deleteById(cartItemId);
        cart.getCartItems().removeIf(item -> item.getId() == cartItemId);
        return cartRepository.save(cart);
    }

    @Override
    public Cart updateCartItemQuantity(long cartId, long cartItemId, int quantity) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found with id " + cartId));
        CartItem cartItem = cart.getCartItems().stream().filter(item -> item.getId() == cartItemId).findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found with id " + cartItemId));
        cartItem.setQuantity(quantity);
        return cartRepository.save(cart);
    }
}
