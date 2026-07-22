package com.shahzad.shopshhere.repository;

import com.shahzad.shopshhere.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Search by name (for navbar search)
    List<Product> findByNameContainingIgnoreCase(String name);

    // Filter by category
    List<Product> findByCategoryId(Long categoryId);

    // Pagination support (for products page)
    Page<Product> findAll(Pageable pageable);

    // Search + pagination combined (navbar search bar)
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);

    // Latest products for home page
    List<Product> findTop8ByOrderByIdDesc();
}