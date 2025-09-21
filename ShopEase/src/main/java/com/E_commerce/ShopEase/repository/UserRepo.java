package com.E_commerce.ShopEase.repository;

import com.E_commerce.ShopEase.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

    User getUserByName(String name);
}
