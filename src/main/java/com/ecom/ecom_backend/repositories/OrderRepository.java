package com.ecom.ecom_backend.repositories;

import com.ecom.ecom_backend.models.Order;
import com.ecom.ecom_backend.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}
