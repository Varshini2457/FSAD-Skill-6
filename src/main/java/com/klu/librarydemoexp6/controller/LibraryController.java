package com.klu.librarydemoexp6.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.klu.librarydemoexp6.model.Book;

@RestController
public class LibraryController {

    private List<Book> bookList = new ArrayList<>();

   
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System!";
    }

    @GetMapping("/count")
    public int getBookCount() {
        return 900;
    }

    @GetMapping("/price")
    public double getPrice() {
        return 422.99;
    }

    @GetMapping("/books")
    public List<String> getBooks() {
        return Arrays.asList(
                "Spring Boot",
                "Java Development",
                "Monolithic architechture",
                "REST API Development"
        );
    }
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Details of Book with ID: " + id;
    }

    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "You searched for book: " + title;
    }

    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return "Books written by Author: " + name;
    }


    @PostMapping("addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully!";
    }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}