package com.example.demo421.controller;

import com.example.demo421.ResourceNotFoundException;
import com.example.demo421.entity.Book;
import com.example.demo421.repository.BookRepository;
import com.example.demo421.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("{id}")
    public Book getBook(@PathVariable Long id) {
       return bookService.findById(id).orElseThrow(()->new ResourceNotFoundException("Book not found with id " + id));
    };

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.save(book);
    }

    @DeleteMapping("{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteById(id);
        return "deleted Book where id = " + id;
    };

    @PatchMapping
    public Book updateBook(@RequestBody Book book) {
      Book book1 = bookService.findById(book.getId()).orElseThrow(()->new ResourceNotFoundException("Book not found with id " + book.getId()));

      book1.setAuthor(book.getAuthor());
      book1.setName(book.getName());
      return bookService.save(book1);
    };

    @GetMapping("/listAll")
    public List<Book> getAllBooks() {
        return bookService.findAll();
    };
}
