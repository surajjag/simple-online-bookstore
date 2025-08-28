package com.bookstore.controller;

import com.bookstore.entity.User;
import com.bookstore.service.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class UserController {
    @Autowired
    private UserServices service;

    @GetMapping("/create")
    public String create(){
        return "User/create";
    }
    @PostMapping("/create")
    public String addUser(@ModelAttribute User u){
        service.save(u);
        return "redirect:/login";
    }
/*    @GetMapping("/Usertable")
    public ModelAndView uTable(){
        List<User> list=service.getAllUser();
        return new ModelAndView("User/utable","utab",list);
    }*/


}
