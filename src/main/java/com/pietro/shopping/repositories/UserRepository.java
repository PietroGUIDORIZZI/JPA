package com.pietro.shopping.repositories;

import com.pietro.shopping.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

//@Repository herdado de JpaRepository;
public interface UserRepository extends JpaRepository<User, Long> {

    List<User> id(Long id);
}
