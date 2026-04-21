package com.cg.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cg.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {}