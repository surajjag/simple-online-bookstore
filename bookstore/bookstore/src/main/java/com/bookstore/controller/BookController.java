package com.bookstore.controller;

import com.bookstore.entity.Book;
import com.bookstore.service.BookServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class BookController {
    @Autowired
    private BookServices service;

    @GetMapping("/")
    public String home() {
        return "home";
    }


    @GetMapping("/contact")
    public String Contact() {
        return "Book/Contact";

    }
    @GetMapping("/login")
    public String login() {

        return "Book/login";
    }
    @GetMapping("/book_reg")
    public String book_reg() {

        return "Book/bookreg";
    }
    @GetMapping("/shop")
    public ModelAndView book_shop() {
            List<Book> list=service.getAllBook();
            return new ModelAndView("Admin/shop","suraj1",list);
    }
    @PostMapping("/save")
    public String addBook(@ModelAttribute Book b){
        service.save(b);
        return "redirect:/shop";
        
    }

    @GetMapping("/table")
    public ModelAndView table(){
        List<Book> list=service.getAllBook();
        return new ModelAndView("Book/table","suraj",list);
    }
   /* @GetMapping("/shop")
    public ModelAndView shop(){
        List<Book> list=service.getAllBook();
        return new ModelAndView("shop","suraj",list);
    }
*/
  /* @RequestMapping("/mylist/{id}")
   public String getMyList(@PathVariable("id") int id){
       Book b=service.getBookById(id);
       return "";
   }*/

}






