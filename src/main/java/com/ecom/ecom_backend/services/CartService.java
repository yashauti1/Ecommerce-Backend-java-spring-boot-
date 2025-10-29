package com.ecom.ecom_backend.services;

import com.ecom.ecom_backend.models.Cart;
import com.ecom.ecom_backend.models.User;
import com.ecom.ecom_backend.repositories.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    // Add item to cart
    public Cart addToCart(Cart cart) {
        return cartRepository.save(cart);
    }

    // Get all items in a user's cart
    public List<Cart> getUserCart(User user) {
        return cartRepository.findByUser(user);
    }

    // Remove item from cart
    public void removeFromCart(Long id) {
        cartRepository.deleteById(id);
    }

    // Clear entire cart
    public void clearCart(User user) {
        List<Cart> items = cartRepository.findByUser(user);
        cartRepository.deleteAll(items);
    }
}
