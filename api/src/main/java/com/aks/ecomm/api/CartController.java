package com.aks.ecomm.api;

import com.aks.ecomm.cart.Cart;
import com.aks.ecomm.cart.CartItem;
import com.aks.ecomm.cart.CartService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/api/public/cart")
    public Iterable<Cart> getCarts() {
        return cartService.getAllCarts();
    }

    @GetMapping("/api/public/cart/{id}")
    public Cart getCart(@PathVariable long id) {
        return cartService.getCartById(id);
    }

    @PostMapping("/api/admin/cart")
    public Cart createCart(@RequestBody Cart cart) {
        return cartService.createCart(cart);
    }

    @DeleteMapping("/api/admin/cart/{id}")
    public Cart deleteCart(@PathVariable long id) {
        return cartService.deleteCart(id);
    }

    @PostMapping("/api/admin/cart/{cartId}/items")
    public Cart addCartItem(@PathVariable long cartId, @Valid @RequestBody CartItem cartItem) {
        return cartService.addCartItem(cartId, cartItem);
    }

    @DeleteMapping("/api/admin/cart/{cartId}/items/{cartItemId}")
    public Cart removeCartItem(@PathVariable long cartId, @PathVariable long cartItemId) {
        return cartService.removeCartItem(cartId, cartItemId);
    }

    @PutMapping("/api/admin/cart/{cartId}/items/{cartItemId}")
    public Cart updateCartItemQuantity(@PathVariable long cartId, @PathVariable long cartItemId,
            @RequestParam int quantity) {
        return cartService.updateCartItemQuantity(cartId, cartItemId, quantity);
    }
}
