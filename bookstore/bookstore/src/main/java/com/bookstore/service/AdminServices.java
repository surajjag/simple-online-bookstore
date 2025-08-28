package com.bookstore.service;

import com.bookstore.entity.Book;
import com.bookstore.entity.MyBookList;
import com.bookstore.entity.User;
import com.bookstore.repository.UserBookRepository;
import com.bookstore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AdminServices {
    @Autowired
    private UserRepository URepo;
    @Autowired
    private UserBookRepository ub;


    public List<User> getAllUser(){
        return URepo.findAll();

    }


    public void saveBook(MyBookList myBookList){
        ub.save(myBookList);

    }

}
