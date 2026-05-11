package com.bookstore.onlinebookstore.controller;

import com.bookstore.onlinebookstore.model.Book;
import com.bookstore.onlinebookstore.repository.BookRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    // GET ALL BOOKS
    @GetMapping("/books")
    public List<Book> getBooks() {

        return bookRepository.findAll();
    }

    // ADD BOOK
    @PostMapping("/addBook")
    public Book addBook(@RequestBody Book book) {

        return bookRepository.save(book);
    }

    @DeleteMapping("/deleteBook/{id}")
    public String deleteBook(@PathVariable int id) {

        bookRepository.deleteById(id);

        return "Book Deleted Successfully";
    }
}