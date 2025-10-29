package com.ecom.ecom_backend.repositories;

import com.ecom.ecom_backend.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Custom query: find user by email
    User findByEmail(String email);
}
