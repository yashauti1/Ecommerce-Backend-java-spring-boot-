package com.ecom.ecom_backend.controllers;

import com.ecom.ecom_backend.models.Cart;
import com.ecom.ecom_backend.models.User;
import com.ecom.ecom_backend.services.CartService;
import com.ecom.ecom_backend.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    // ➕ Add item to cart
    @PostMapping("/add")
    public Cart addToCart(@RequestBody Cart cart) {
        return cartService.addToCart(cart);
    }

    // 🛒 Get all cart items for a user
    @GetMapping("/{userId}")
    public List<Cart> getCartItems(@PathVariable Long userId) {
        User user = userService.getUserById(userId);
        return cartService.getUserCart(user);
    }

    // ❌ Remove an item
    @DeleteMapping("/remove/{cartId}")
    public String removeFromCart(@PathVariable Long cartId) {
        cartService.removeFromCart(cartId);
        return "Item removed from cart!";
    }

    // 🧹 Clear full cart
    @DeleteMapping("/clear/{userId}")
    public String clearCart(@PathVariable Long userId) {
        User user = userService.getUserById(userId);
        cartService.clearCart(user);
        return "Cart cleared!";
    }
}
