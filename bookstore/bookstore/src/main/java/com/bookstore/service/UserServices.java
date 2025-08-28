package com.bookstore.service;

import com.bookstore.entity.User;
import com.bookstore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@Service
public class UserServices {
    @Autowired
    private UserRepository URepo;

    public void save(User s){
        URepo.save(s);
    }/*
    public List<User> getAllUser(){
        return URepo.findAll();

    }*/
}
