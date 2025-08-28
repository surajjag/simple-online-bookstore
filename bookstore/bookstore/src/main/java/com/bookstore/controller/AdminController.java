package com.bookstore.controller;

import com.bookstore.entity.Book;
import com.bookstore.entity.User;
import com.bookstore.service.AdminServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class AdminController {
    @Autowired
    private AdminServices aService;
    @GetMapping("/admin")
    public String admin(){
        return "Admin/atable";
    }

    @GetMapping("/AdminWeb")
    public String adminPage() {
        return "Admin/AdminWeb"; // matches AdminWeb.html
    }
  /*  @GetMapping("/utable")
    public String usertable()
    {
        return "Admin/utable";
    }*/
    @GetMapping("/utable")
   public ModelAndView userTable(){
        List<User> list =aService.getAllUser();
        return new ModelAndView("Admin/utable","utab",list);
    }
    @GetMapping("/order")
    public String ordertable(){
        return "Admin/order";
    }


}
