package com.ecom.ecom_backend.repositories;

import com.ecom.ecom_backend.models.Cart;
import com.ecom.ecom_backend.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    // Get all cart items for a user
    List<Cart> findByUser(User user);
}
