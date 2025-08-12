package com.example.product_catalog_extended.repositories;

import com.example.product_catalog_extended.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
