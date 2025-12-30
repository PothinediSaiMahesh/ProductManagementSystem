package com.example.project.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
