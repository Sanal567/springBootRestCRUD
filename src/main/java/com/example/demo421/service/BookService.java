package com.example.demo421.service;

import com.example.demo421.BookPatchRequest;
import com.example.demo421.entity.Book;
import com.example.demo421.repository.BookRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public Optional<Book> findById(Long id){
        return bookRepository.findById(id);
    }

    public List<Book> findAllByName(String name){
        return bookRepository.findAllByName(name);
    }

    public Book save(Book book){
        return bookRepository.save(book);
    }

    public  List<Book> findAll(){
        return bookRepository.findAll();
    }

    public void deleteById(Long id){
        bookRepository.deleteById(id);
    }

    public Book partialUpdate(Long id, BookPatchRequest request) {
        Book existingBook = bookRepository.findById(id).orElseThrow(()->new EntityNotFoundException("User not found"));

        if(request.getNname()!=null)
            existingBook.setName( request.getNname());

        if (request.getAuthor()!=null)
            existingBook.setAuthor( request.getAuthor());

        return  bookRepository.save(existingBook);
    }
}
