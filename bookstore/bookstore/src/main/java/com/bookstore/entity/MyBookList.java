package com.bookstore.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "UserBook")
public class MyBookList {
    @Id
    private int id;
    private  String name;
    private String author;

    public MyBookList(){

    }

    public MyBookList(String author, int id, String name, String price) {
        this.author = author;
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNmae() {
        return name;
    }

    public void setNmae(String nmae) {
        this.name = nmae;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    private String price;

}
