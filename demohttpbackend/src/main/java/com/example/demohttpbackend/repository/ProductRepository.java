package com.example.demohttpbackend.repository;

import com.example.demohttpbackend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

@SuppressWarnings("NullableProblems")
public interface ProductRepository extends JpaRepository<Product, Integer> {

}
