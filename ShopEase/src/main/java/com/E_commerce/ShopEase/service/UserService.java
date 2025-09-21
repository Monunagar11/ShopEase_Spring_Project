package com.E_commerce.ShopEase.service;

import com.E_commerce.ShopEase.model.User;
import com.E_commerce.ShopEase.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

    public User createUser(User user) {
        return userRepo.save(user);
    }


    public User getUserById(Long id) {
        return userRepo.findById(id)
                .orElseThrow(()->new RuntimeException("User not found with id" +id));
    }


    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public User getUser(User user) {
       return userRepo.getUserByName(user.getName());
    }

    public User updateUser(Long id, User user) {

        Optional<User> existingUserGet = userRepo.findById(id);


        if(existingUserGet.isPresent()){
            User existingUserUpdate = existingUserGet.get();
            existingUserUpdate.setName(user.getName());
            existingUserUpdate.setEmail(user.getEmail());
            return userRepo.save(existingUserUpdate);
        }
        else {
            throw new RuntimeException("User Not Found with id "+id);
        }

    }

    public void deletUserById(Long id) {
        userRepo.deleteById(id);
    }
}
