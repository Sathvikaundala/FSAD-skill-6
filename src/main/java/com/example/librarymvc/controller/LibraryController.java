package com.example.librarymvc.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.librarymvc.model.Book;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();


    // 1 Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }


    // 2 Return total books
    @GetMapping("/count")
    public int countBooks() {
        return 100;
    }


    // 3 Return book price
    @GetMapping("/price")
    public double bookPrice() {
        return 499.99;
    }


    // 4 Return list of book titles
    @GetMapping("/books")
    public List<String> getBooks() {

        List<String> books = new ArrayList<>();

        books.add("Java Programming");
        books.add("Spring Boot Guide");
        books.add("Python Basics");

        return books;
    }


    // 5 Get book by ID using PathVariable
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Details of Book ID: " + id;
    }


    // 6 Search book using RequestParam
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book: " + title;
    }


    // 7 Author details
    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return "Books written by Author: " + name;
    }


    // 8 Add book using POST
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {

        bookList.add(book);

        return "Book Added Successfully";
    }


    // 9 View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }

}