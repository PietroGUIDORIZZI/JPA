package com.pietro.shopping.repositories;

import com.pietro.shopping.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
