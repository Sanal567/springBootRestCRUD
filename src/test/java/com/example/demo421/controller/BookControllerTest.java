package com.example.demo421.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.example.demo421.entity.Book;
import com.example.demo421.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.Optional;

@WebMvcTest(BookController.class)
public class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private BookService bookService;


    @Test
    public void shouldGetBook() throws Exception{
        Book mockBook = new Book(1L,"JDK25", "Sunil N");
        when(bookService.findById(1L)).thenReturn(Optional.of(mockBook));

        mockMvc.perform(get("/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("JDK25"))
                .andExpect(jsonPath("$.author").value("Sunil N"));
    }


    @Test
    public void shouldCreateBook() throws Exception{
        Book input = new Book(2L, "JDK11", "Anil N");
        Book saved = new Book(2L, "JDK11", "Anil N");
        when(bookService.save(any(Book.class))).thenReturn(saved);

        mockMvc.perform(post("/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(2L))
                .andExpect(jsonPath("$.name").value("JDK11"))
                .andExpect(jsonPath("$.author").value("Anil N"));
    }

}
