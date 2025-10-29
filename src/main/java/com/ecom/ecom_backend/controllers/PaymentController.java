package com.ecom.ecom_backend.controllers;

import com.ecom.ecom_backend.models.Payment;
import com.ecom.ecom_backend.services.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // ➕ Create a payment
    @PostMapping("/create")
    public Payment createPayment(@RequestBody Map<String, String> request) {
        Long orderId = Long.parseLong(request.get("orderId"));
        String method = request.get("method");
        String status = request.get("status");
        String txnId = request.get("transactionId");

        return paymentService.createPayment(orderId, method, status, txnId);
    }

    // 📋 Get all payments
    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    // 🔍 Get payment by ID
    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }

    // ❌ Delete a payment
    @DeleteMapping("/{id}")
    public String deletePayment(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return "Payment deleted successfully!";
    }
}
