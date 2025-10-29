package com.ecom.ecom_backend.services;

import com.ecom.ecom_backend.models.Order;
import com.ecom.ecom_backend.models.Product;
import com.ecom.ecom_backend.models.User;
import com.ecom.ecom_backend.repositories.OrderRepository;
import com.ecom.ecom_backend.repositories.UserRepository;
import com.ecom.ecom_backend.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    // 🧾 Create order
    public Order createOrder(Long userId, List<Long> productIds) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        List<Product> products = productRepository.findAllById(productIds);
        if (products.isEmpty()) {
            throw new RuntimeException("No valid products found");
        }

        double total = products.stream()
                .mapToDouble(Product::getPrice)
                .sum();

        Order order = new Order();
        order.setUser(userOpt.get());
        order.setProducts(products);
        order.setTotalAmount(total);
        order.setStatus("PENDING");
        order.setCreatedAt(LocalDateTime.now());

        return orderRepository.save(order);
    }

    // 📋 Get all orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // 👤 Get orders by user
    public List<Order> getOrdersByUser(Long userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        return orderRepository.findByUser(userOpt.get());
    }

    // 🚚 Update order status
    public Order updateOrderStatus(Long orderId, String status) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isEmpty()) {
            throw new RuntimeException("Order not found");
        }
        Order order = orderOpt.get();
        order.setStatus(status);
        return orderRepository.save(order);
    }

    // ❌ Delete order
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}

