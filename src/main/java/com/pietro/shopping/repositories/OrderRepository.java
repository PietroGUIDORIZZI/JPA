package com.pietro.shopping.repositories;

import com.pietro.shopping.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
    
}
