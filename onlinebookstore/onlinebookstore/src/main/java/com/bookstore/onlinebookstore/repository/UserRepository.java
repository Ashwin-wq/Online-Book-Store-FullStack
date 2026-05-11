package com.bookstore.onlinebookstore.repository;

import com.bookstore.onlinebookstore.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {

    User findByUserEmail(String userEmail);

}