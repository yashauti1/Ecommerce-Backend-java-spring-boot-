package com.ecom.ecom_backend.services;

import com.ecom.ecom_backend.models.Order;
import com.ecom.ecom_backend.models.Payment;
import com.ecom.ecom_backend.repositories.PaymentRepository;
import com.ecom.ecom_backend.repositories.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    // ✅ Create new payment
    public Payment createPayment(Long orderId, String method, String status, String transactionId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found!"));

        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setPaymentMethod(method);
        payment.setPaymentStatus(status);
        payment.setTransactionId(transactionId);
        payment.setPaymentDate(LocalDateTime.now());

        return paymentRepository.save(payment);
    }

    // 📋 Get all payments
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // 🔍 Get payment by ID
    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id).orElse(null);
    }

    // 🔍 Get by transactionId
    public Payment getByTransactionId(String txnId) {
        return paymentRepository.findByTransactionId(txnId);
    }

    // ❌ Delete payment
    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }
}
