package com.ecom.ecom_backend.services;

import com.ecom.ecom_backend.models.User;
import com.ecom.ecom_backend.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 1️⃣ Save a user
    public User saveUser(User user) {
        User savedUser = userRepository.save(user);
        System.out.println("User added successfully: " + savedUser.getName());
        return savedUser;
    }

    // 2️⃣ Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 3️⃣ Get user by email
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // 4️⃣ Get user by ID
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // 5️⃣ Delete user
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
        System.out.println("User deleted successfully: ID = " + id);
    }
}
