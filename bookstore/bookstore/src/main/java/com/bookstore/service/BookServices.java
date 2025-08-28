package com.bookstore.service;


import com.bookstore.entity.Book;
import com.bookstore.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServices {
    @Autowired
    private BookRepository bRepo;

    public void save(Book b) {
        bRepo.save(b);

    }
public List<Book> getAllBook(){

        return bRepo.findAll();
}
   /* public Book getBookById(int id){
        return bRepo.findAllById(id).get();
    }*/
}