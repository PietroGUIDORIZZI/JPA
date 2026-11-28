package com.pietro.shopping.repositories;

import com.pietro.shopping.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> id(Long id);
}
