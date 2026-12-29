package com.example.demo421.controller;

import com.example.demo421.BookPatchRequest;
import com.example.demo421.ResourceNotFoundException;
import com.example.demo421.entity.Book;
import com.example.demo421.repository.BookRepository;
import com.example.demo421.service.BookService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "tag_at_class_level", description = "Books related class level tag")
@RestController
@RequestMapping("/")
class BookController {

    @Autowired
    private BookService bookService;

    @Tag(name = "Find Book by id")
    @GetMapping("{id}")
    public ResponseEntity<Book> getBook(@PathVariable Long id) {
       Book book = bookService.findById(id).orElseThrow(()->new ResourceNotFoundException("Book not found with id " + id));
       return ResponseEntity.ok(book);
    };

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book savedBook = bookService.save(book);
        return new ResponseEntity<>(savedBook,HttpStatus.CREATED);
    }

    @DeleteMapping("{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteById(id);
        return "deleted Book where id = " + id;
    };

    @PutMapping("{id}")
    public Book updateBook(@RequestBody Book book, @PathVariable Long id) {
        book.setId(id);
      return bookService.save(book);
    };

    @PatchMapping("{id}")
    public Book patchBook(@RequestBody BookPatchRequest request, @PathVariable Long id) {
        return bookService.partialUpdate(id,request);
    }

    @GetMapping("/listAll")
    public List<Book> getAllBooks() {
        return bookService.findAll();
    };
}
