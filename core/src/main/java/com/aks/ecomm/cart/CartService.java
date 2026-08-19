package com.aks.ecomm.cart;

public interface CartService {

    Iterable<Cart> getAllCarts();

    Cart getCartById(long id);

    Cart createCart(Cart cart);

    Cart deleteCart(long id);

    Cart addCartItem(long cartId, CartItem cartItem);

    Cart removeCartItem(long cartId, long cartItemId);

    Cart updateCartItemQuantity(long cartId, long cartItemId, int quantity);
}
