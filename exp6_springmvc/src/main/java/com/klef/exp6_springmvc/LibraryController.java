package com.klef.exp6_springmvc;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
public class LibraryController {

    List<String> books = new ArrayList<>();

    // 1. Welcome
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Library System";
    }

    // 2. Count
    @GetMapping("/count")
    public int count() {
        return 10;
    }

    // 3. Price
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    // 4. Get Books
    @GetMapping("/books")
    public List<String> getBooks() {
        books.clear();   // avoid duplicates
        books.add("Java");
        books.add("Spring Boot");
        books.add("React");
        return books;
    }

    // 5. Path Variable
    @GetMapping("/books/{id}")
    public String getBook(@PathVariable int id) {
        return "Book ID : " + id;
    }

    // 6. Request Param
    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching for book : " + title;
    }

    // 7. Author
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Author : " + name;
    }

    // 8. Add Book (POST)
    @PostMapping("/addbook")
    public String addBook(@RequestBody String book) {
        books.add(book);
        return "Book Added : " + book;
    }

    // 9. View Books
    @GetMapping("/viewbooks")
    public List<String> viewBooks() {
        return books;
    }

}